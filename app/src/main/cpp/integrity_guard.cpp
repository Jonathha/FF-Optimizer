// Verificações nativas de integridade e instrumentação.
//
// Princípios:
//  - Nenhum sinal depende só de nomes: a busca por "frida" em /proc/self/maps continua, mas é apenas uma
//    camada. As demais olham comportamento (threads, porta do servidor, páginas de código alteradas,
//    trampolins de hook, bibliotecas em locais impossíveis para o app oficial).
//  - Cada sinal tem um peso. Só há bloqueio quando a soma passa do limite, então um sinal fraco isolado
//    (ex.: página anônima executável criada por um driver de GPU) não derruba aparelhos legítimos.
//  - Leituras de /proc e da memória usam syscalls diretas (aarch64/x86_64) para não passar por funções da
//    libc que um hook pode ter trocado. Em outras ABIs cai para a libc (menos resistente, mas funcional).
//  - Sinais conclusivos ficam "travados" (latch) até o processo terminar: esconder o hook depois não limpa.
//  - O resultado devolvido ao Kotlin é um cookie ligado a um nonce e a uma semente aleatória do processo,
//    não um boolean que bastaria forçar para `true`.
//
// Limite conhecido: código do lado do cliente nunca é prova definitiva. Quem controla o processo pode
// desligar estas verificações. A autoridade final é o Worker (atestação de hardware, certificado e SHA-256
// oficiais do APK); este módulo aumenta o custo da instrumentação e informa o servidor.

#include <jni.h>

#include <arpa/inet.h>
#include <dlfcn.h>
#include <fcntl.h>
#include <netinet/in.h>
#include <poll.h>
#include <pthread.h>
#include <sys/socket.h>
#include <sys/syscall.h>
#include <time.h>
#include <unistd.h>

#include <algorithm>
#include <cctype>
#include <cerrno>
#include <cstdint>
#include <cstdio>
#include <cstdlib>
#include <cstring>
#include <string>
#include <vector>

#if defined(__aarch64__) || defined(__x86_64__)
#define IG_RAW_SYSCALLS 1
#endif

namespace {

// ---------------------------------------------------------------------------------------------
// Sinais e pesos
// ---------------------------------------------------------------------------------------------
enum : uint32_t {
    kTracer            = 1u << 0,   // TracerPid != 0 em qualquer thread
    kNameInMaps        = 1u << 1,   // nome conhecido de framework de instrumentação em /proc/self/maps
    kFridaPort         = 1u << 2,   // algo em 127.0.0.1:27042 responde ao handshake D-Bus do Frida
    kFridaThread       = 1u << 3,   // thread típica do agente (gum-js-loop, pool-frida...)
    kGlibThreads       = 1u << 4,   // par gmain + gdbus (típico do agente, fraco isoladamente)
    kUntrustedPath     = 1u << 5,   // código executável mapeado de /data/local/tmp, /sdcard etc.
    kAnonRwx           = 1u << 6,   // página anônima rwx fora de JIT/ART (fraco)
    kMemfdExec         = 1u << 7,   // memfd executável que não é cache do JIT (fraco)
    kOwnCodePatched    = 1u << 8,   // código das bibliotecas do app difere do arquivo em disco
    kSystemCodePatched = 1u << 9,   // código de libc/libdl difere do arquivo em disco
    kHookTrampoline    = 1u << 10,  // prólogo de função da libc com salto típico de hook inline
    kSignatureInvalid  = 1u << 11,  // assinatura do APK não confere (decidida no Kotlin)
    kStateUnreadable   = 1u << 12,  // /proc essencial ilegível: falha fechada, como antes
};

constexpr int kBlockScore = 3;
constexpr uint32_t kLatchMask = kTracer | kNameInMaps | kFridaPort | kFridaThread | kUntrustedPath |
                                kOwnCodePatched | kSignatureInvalid;

int weight_of(uint32_t flag) {
    switch (flag) {
        case kTracer: case kNameInMaps: case kFridaPort: case kFridaThread: case kUntrustedPath:
        case kOwnCodePatched: case kSignatureInvalid: case kStateUnreadable:
            return 3;
        case kGlibThreads: case kSystemCodePatched: case kHookTrampoline:
            return 2;
        default:
            return 1;
    }
}

int score_of(uint32_t flags) {
    int score = 0;
    for (uint32_t bit = 1; bit != 0 && bit <= kStateUnreadable; bit <<= 1) {
        if (flags & bit) score += weight_of(bit);
    }
    return score;
}

bool is_blocked(uint32_t flags) { return score_of(flags) >= kBlockScore; }

// ---------------------------------------------------------------------------------------------
// Acesso a /proc e à memória sem passar pela libc quando possível
// ---------------------------------------------------------------------------------------------
#ifdef IG_RAW_SYSCALLS
inline long raw_syscall(long nr, long a0 = 0, long a1 = 0, long a2 = 0, long a3 = 0) {
#if defined(__aarch64__)
    register long x8 __asm__("x8") = nr;
    register long x0 __asm__("x0") = a0;
    register long x1 __asm__("x1") = a1;
    register long x2 __asm__("x2") = a2;
    register long x3 __asm__("x3") = a3;
    __asm__ volatile("svc #0" : "+r"(x0) : "r"(x8), "r"(x1), "r"(x2), "r"(x3) : "memory", "cc");
    return x0;
#else
    long ret;
    register long r10 __asm__("r10") = a3;
    __asm__ volatile("syscall" : "=a"(ret) : "a"(nr), "D"(a0), "S"(a1), "d"(a2), "r"(r10)
                     : "rcx", "r11", "memory");
    return ret;
#endif
}
int sys_open(const char* path, int flags) {
    return static_cast<int>(raw_syscall(__NR_openat, AT_FDCWD, reinterpret_cast<long>(path), flags | O_CLOEXEC, 0));
}
long sys_read(int fd, void* buf, size_t n) { return raw_syscall(__NR_read, fd, reinterpret_cast<long>(buf), static_cast<long>(n)); }
long sys_pread(int fd, void* buf, size_t n, uint64_t off) {
    return raw_syscall(__NR_pread64, fd, reinterpret_cast<long>(buf), static_cast<long>(n), static_cast<long>(off));
}
void sys_close(int fd) { raw_syscall(__NR_close, fd); }
long sys_getdents(int fd, void* buf, size_t n) { return raw_syscall(__NR_getdents64, fd, reinterpret_cast<long>(buf), static_cast<long>(n)); }
#else
int sys_open(const char* path, int flags) { int fd = ::open(path, flags | O_CLOEXEC); return fd < 0 ? -errno : fd; }
long sys_read(int fd, void* buf, size_t n) { long r = ::read(fd, buf, n); return r < 0 ? -errno : r; }
long sys_pread(int fd, void* buf, size_t n, uint64_t off) { long r = ::pread64(fd, buf, n, static_cast<off64_t>(off)); return r < 0 ? -errno : r; }
void sys_close(int fd) { ::close(fd); }
long sys_getdents(int fd, void* buf, size_t n) { long r = ::syscall(__NR_getdents64, fd, buf, n); return r < 0 ? -errno : r; }
#endif

bool read_file(const char* path, std::string& out, size_t cap) {
    out.clear();
    int fd = sys_open(path, O_RDONLY);
    if (fd < 0) return false;
    char buf[8192];
    for (;;) {
        long n = sys_read(fd, buf, sizeof(buf));
        if (n == -EINTR) continue;
        if (n < 0) { sys_close(fd); return false; }
        if (n == 0) break;
        out.append(buf, static_cast<size_t>(n));
        if (out.size() > cap) break;
    }
    sys_close(fd);
    return true;
}

// Leitor da memória do próprio processo via /proc/self/mem: erro em vez de SIGSEGV se o mapa sumiu.
struct MemReader {
    int fd;
    MemReader() : fd(sys_open("/proc/self/mem", O_RDONLY)) {}
    ~MemReader() { if (fd >= 0) sys_close(fd); }
    MemReader(const MemReader&) = delete;
    MemReader& operator=(const MemReader&) = delete;
    bool read(uint64_t addr, void* out, size_t n, bool direct_ok) const {
        if (fd >= 0) {
            size_t done = 0;
            while (done < n) {
                long r = sys_pread(fd, static_cast<char*>(out) + done, n - done, addr + done);
                if (r == -EINTR) continue;
                if (r <= 0) return false;
                done += static_cast<size_t>(r);
            }
            return true;
        }
        if (!direct_ok) return false;
        std::memcpy(out, reinterpret_cast<const void*>(addr), n);
        return true;
    }
};

int64_t now_ms() {
    timespec ts{};
    clock_gettime(CLOCK_MONOTONIC, &ts);
    return static_cast<int64_t>(ts.tv_sec) * 1000 + ts.tv_nsec / 1000000;
}

// ---------------------------------------------------------------------------------------------
// /proc/self/maps
// ---------------------------------------------------------------------------------------------
struct Mapping {
    uint64_t start = 0, end = 0, offset = 0;
    bool r = false, w = false, x = false;
    std::string path;
};

bool parse_maps(const std::string& text, std::vector<Mapping>& out) {
    size_t pos = 0;
    while (pos < text.size()) {
        size_t eol = text.find('\n', pos);
        if (eol == std::string::npos) eol = text.size();
        std::string line = text.substr(pos, eol - pos);
        pos = eol + 1;
        if (line.empty()) continue;
        unsigned long long s = 0, e = 0, off = 0;
        char perms[8] = {0};
        int consumed = 0;
        if (std::sscanf(line.c_str(), "%llx-%llx %7s %llx %*s %*s %n", &s, &e, perms, &off, &consumed) < 4) continue;
        Mapping m;
        m.start = s; m.end = e; m.offset = off;
        m.r = perms[0] == 'r'; m.w = perms[1] == 'w'; m.x = perms[2] == 'x';
        if (consumed > 0 && static_cast<size_t>(consumed) <= line.size()) m.path = line.substr(static_cast<size_t>(consumed));
        while (!m.path.empty() && (m.path.back() == ' ' || m.path.back() == '\r')) m.path.pop_back();
        out.push_back(std::move(m));
    }
    return !out.empty();
}

bool starts_with(const std::string& s, const char* prefix) { return s.rfind(prefix, 0) == 0; }
bool ends_with(const std::string& s, const char* suffix) {
    size_t n = std::strlen(suffix);
    return s.size() >= n && s.compare(s.size() - n, n, suffix) == 0;
}
bool contains(const std::string& s, const char* part) { return s.find(part) != std::string::npos; }

bool is_system_path(const std::string& p) {
#ifdef IG_HOST_TEST
    if (starts_with(p, "/usr/lib/") || starts_with(p, "/lib/")) return true;   // só nos testes de host
#endif
    return starts_with(p, "/system/") || starts_with(p, "/apex/") || starts_with(p, "/vendor/") ||
           starts_with(p, "/product/") || starts_with(p, "/system_ext/") || starts_with(p, "/odm/");
}

// Verifica se o mapeamento pertence ao mesmo APK/diretório da biblioteca nativa.
bool belongs_to_own_install(const std::string& path, const std::string& prefix) {
    if (prefix.empty() || path.size() < prefix.size() ||
        path.compare(0, prefix.size(), prefix) != 0) return false;
    if (path.size() == prefix.size()) return true;
    const char next = path[prefix.size()];
    return next == '/' || (next == '!' && path.compare(prefix.size(), 2, "!/") == 0);
}

// Locais de onde o app oficial jamais carrega código executável.
// /mnt/expand e /mnt/asec são exceções somente para o próprio pacote instalado.
bool is_untrusted_exec_path(const std::string& p, const std::string& own) {
    if ((starts_with(p, "/mnt/expand/") || starts_with(p, "/mnt/asec/")) &&
        belongs_to_own_install(p, own)) return false;
    return starts_with(p, "/data/local/tmp/") || starts_with(p, "/sdcard/") || starts_with(p, "/storage/") ||
           starts_with(p, "/mnt/") || starts_with(p, "/data/media/");
}

// Nomes de áreas anônimas que o runtime/alocadores usam; não são sinal de nada.
bool is_runtime_anon(const std::string& p) {
    return contains(p, "dalvik") || contains(p, "jit") || contains(p, "ashmem") || contains(p, "linker_alloc") ||
           contains(p, "scudo") || contains(p, "libc_malloc") || contains(p, "GWP-ASan") || contains(p, "stack");
}

// Âncora para descobrir em qual mapeamento a própria biblioteca está.
extern "C" __attribute__((noinline, used)) int ig_anchor() { return 0x1d2c; }

// ---------------------------------------------------------------------------------------------
// Código executável em memória x arquivo em disco
// ---------------------------------------------------------------------------------------------
constexpr size_t kChunk = 64 * 1024;

// Número de bytes divergentes; -1 se não deu para comparar (sem sinal).
long compare_with_file(const Mapping& m, const MemReader& mem, size_t cap) {
    const std::string& path = m.path;
    if (path.empty() || path[0] != '/' || ends_with(path, " (deleted)")) return -1;
    int fd = sys_open(path.c_str(), O_RDONLY);
    if (fd < 0) return -1;
    size_t length = static_cast<size_t>(std::min<uint64_t>(m.end - m.start, cap));
    std::vector<unsigned char> disk(kChunk), live(kChunk);
    long diff = 0;
    size_t done = 0;
    bool compared = false;
    while (done < length) {
        size_t want = std::min(kChunk, length - done);
        long n = sys_pread(fd, disk.data(), want, m.offset + done);
        if (n == -EINTR) continue;
        if (n <= 0) break;
        if (!mem.read(m.start + done, live.data(), static_cast<size_t>(n), m.r)) { sys_close(fd); return -1; }
        for (long i = 0; i < n; ++i) diff += disk[static_cast<size_t>(i)] != live[static_cast<size_t>(i)];
        done += static_cast<size_t>(n);
        compared = true;
    }
    sys_close(fd);
    return compared ? diff : -1;
}

// Prefixo que identifica as bibliotecas do app (pasta de instalação ou o próprio APK).
std::string own_prefix(const std::vector<Mapping>& maps) {
    const uint64_t anchor = reinterpret_cast<uint64_t>(&ig_anchor);
    for (const Mapping& m : maps) {
        if (anchor >= m.start && anchor < m.end && !m.path.empty() && m.path[0] == '/') {
            size_t bang = m.path.find("!/");
            if (bang != std::string::npos) return m.path.substr(0, bang);
            if (ends_with(m.path, ".apk")) return m.path;
            size_t slash = m.path.rfind('/');
            return slash == std::string::npos ? m.path : m.path.substr(0, slash);
        }
    }
    return std::string();
}

bool is_code_file(const std::string& p) {
#ifdef IG_HOST_TEST
    (void)p;
    return true;   // o executável de teste faz o papel da biblioteca do app
#else
    return ends_with(p, ".so") || ends_with(p, ".apk");
#endif
}

bool is_libc_core(const std::string& p) {
    size_t slash = p.rfind('/');
    std::string base = slash == std::string::npos ? p : p.substr(slash + 1);
    return base == "libc.so" || base == "libdl.so" || base == "libc.so.6";
}

// ---------------------------------------------------------------------------------------------
// Trampolins de hook inline nos prólogos de funções sensíveis
// ---------------------------------------------------------------------------------------------
bool looks_like_trampoline(const unsigned char* p, size_t n) {
#if defined(__aarch64__)
    if (n < 12) return false;
    uint32_t i0, i1, i2;
    std::memcpy(&i0, p, 4); std::memcpy(&i1, p + 4, 4); std::memcpy(&i2, p + 8, 4);
    if ((i0 & 0xFF00001Fu) == 0x58000010u && i1 == 0xD61F0200u) return true;                        // ldr x16,#; br x16
    if ((i0 & 0x9F00001Fu) == 0x90000010u && (i1 & 0xFFC003FFu) == 0x91000210u && i2 == 0xD61F0200u) return true; // adrp/add/br x16
    return false;
#elif defined(__x86_64__)
    if (n < 13) return false;
    if (p[0] == 0xFF && p[1] == 0x25 && p[2] == 0 && p[3] == 0 && p[4] == 0 && p[5] == 0) return true; // jmp [rip+0]
    if (p[0] == 0x48 && p[1] == 0xB8 && p[10] == 0xFF && p[11] == 0xE0) return true;                   // mov rax,imm64; jmp rax
    if (p[0] == 0x49 && p[1] == 0xBB && p[10] == 0x41 && p[11] == 0xFF && p[12] == 0xE3) return true;  // mov r11,imm64; jmp r11
    return false;
#elif defined(__arm__)
    if (n < 4) return false;
    uint32_t i0;
    std::memcpy(&i0, p, 4);
    return i0 == 0xE51FF004u;                                                                           // ldr pc,[pc,#-4]
#else
    (void)p; (void)n;
    return false;
#endif
}

bool any_hooked_entry(const MemReader& mem) {
    static const char* const names[] = {
        "open", "openat", "read", "write", "fopen", "opendir", "readdir", "readlink", "dlopen",
        "android_dlopen_ext", "mmap", "mprotect", "connect", "send", "recv", "strstr", "strcmp",
        "ptrace", "kill", "exit", "_exit", "abort", "__system_property_get",
    };
    for (const char* name : names) {
        void* sym = dlsym(RTLD_DEFAULT, name);
        if (!sym) continue;
        unsigned char code[16] = {0};
        if (!mem.read(reinterpret_cast<uint64_t>(sym), code, sizeof(code), false)) continue;
        if (looks_like_trampoline(code, sizeof(code))) return true;
    }
    return false;
}

// ---------------------------------------------------------------------------------------------
// Threads e TracerPid
// ---------------------------------------------------------------------------------------------
struct LinuxDirent64 {
    uint64_t d_ino;
    int64_t d_off;
    unsigned short d_reclen;
    unsigned char d_type;
    char d_name[1];
};

long tracer_pid_of(const std::string& status) {
    size_t at = status.find("TracerPid:");
    if (at == std::string::npos) return -1;
    return std::strtol(status.c_str() + at + std::strlen("TracerPid:"), nullptr, 10);
}

std::string thread_name_of(const std::string& status) {
    size_t at = status.find("Name:");
    if (at == std::string::npos) return std::string();
    size_t begin = at + 5;
    while (begin < status.size() && (status[begin] == ' ' || status[begin] == '\t')) ++begin;
    size_t end = status.find('\n', begin);
    return status.substr(begin, end == std::string::npos ? std::string::npos : end - begin);
}

uint32_t scan_threads_and_tracer() {
    uint32_t flags = 0;
    std::string status;
    if (!read_file("/proc/self/status", status, 64 * 1024)) return kStateUnreadable;
    long tracer = tracer_pid_of(status);
    if (tracer < 0) flags |= kStateUnreadable;
    else if (tracer != 0) flags |= kTracer;

    int dir = sys_open("/proc/self/task", O_RDONLY | O_DIRECTORY);
    if (dir < 0) return flags | kStateUnreadable;
    alignas(8) char buffer[4096];
    bool gmain = false, gdbus = false;
    int threads = 0;
    for (;;) {
        long n = sys_getdents(dir, buffer, sizeof(buffer));
        if (n == -EINTR) continue;
        if (n <= 0) break;
        for (long off = 0; off < n;) {
            auto* entry = reinterpret_cast<LinuxDirent64*>(buffer + off);
            off += entry->d_reclen;
            if (entry->d_name[0] == '.' || ++threads > 2048) continue;
            std::string path = std::string("/proc/self/task/") + entry->d_name + "/status";
            std::string text;
            if (!read_file(path.c_str(), text, 16 * 1024)) continue;
            if (tracer_pid_of(text) > 0) flags |= kTracer;
            std::string name = thread_name_of(text);
            if (name == "gum-js-loop" || name == "pool-frida" || name.rfind("frida", 0) == 0) flags |= kFridaThread;
            if (name == "gmain") gmain = true;
            if (name == "gdbus") gdbus = true;
        }
    }
    sys_close(dir);
    if (gmain && gdbus) flags |= kGlibThreads;
    return flags;
}

// ---------------------------------------------------------------------------------------------
// Porta padrão do servidor/Gadget do Frida
// ---------------------------------------------------------------------------------------------
bool frida_handshake_answers(uint16_t port) {
    int s = ::socket(AF_INET, SOCK_STREAM | SOCK_NONBLOCK | SOCK_CLOEXEC, 0);
    if (s < 0) return false;
    sockaddr_in addr{};
    addr.sin_family = AF_INET;
    addr.sin_port = htons(port);
    addr.sin_addr.s_addr = htonl(INADDR_LOOPBACK);
    bool answered = false;
    int r = ::connect(s, reinterpret_cast<sockaddr*>(&addr), sizeof(addr));
    if (r == 0 || errno == EINPROGRESS) {
        pollfd out{s, POLLOUT, 0};
        if (::poll(&out, 1, 100) > 0 && (out.revents & POLLOUT)) {
            int err = 0;
            socklen_t len = sizeof(err);
            if (::getsockopt(s, SOL_SOCKET, SO_ERROR, &err, &len) == 0 && err == 0) {
                static const char probe[] = {'\0', 'A', 'U', 'T', 'H', '\r', '\n'};
                ::send(s, probe, sizeof(probe), MSG_NOSIGNAL);
                pollfd in{s, POLLIN, 0};
                if (::poll(&in, 1, 150) > 0 && (in.revents & POLLIN)) {
                    char reply[64];
                    ssize_t got = ::recv(s, reply, sizeof(reply), 0);
                    answered = got > 0 && memmem(reply, static_cast<size_t>(got), "REJECTED", 8) != nullptr;
                }
            }
        }
    }
    ::close(s);
    return answered;
}

// ---------------------------------------------------------------------------------------------
// Varredura completa
// ---------------------------------------------------------------------------------------------
bool has_indicator_name(std::string line) {
    static const char* const indicators[] = {"frida", "gum-js-loop", "gadget", "xposed", "lsposed", "substrate", "zygisk"};
    for (char& c : line) c = static_cast<char>(std::tolower(static_cast<unsigned char>(c)));
    for (const char* indicator : indicators) {
        if (line.find(indicator) != std::string::npos) return true;
    }
    return false;
}

uint16_t g_frida_port = 27042;   // alterado só pelos testes de host

uint32_t scan_environment() {
    uint32_t flags = scan_threads_and_tracer();

    std::string text;
    std::vector<Mapping> maps;
    if (!read_file("/proc/self/maps", text, 16 * 1024 * 1024) || !parse_maps(text, maps)) {
        return flags | kStateUnreadable;
    }

    {   // Nomes conhecidos: camada barata, fácil de esconder, por isso não é a única.
        size_t pos = 0;
        while (pos < text.size()) {
            size_t eol = text.find('\n', pos);
            if (eol == std::string::npos) eol = text.size();
            if (has_indicator_name(text.substr(pos, eol - pos))) { flags |= kNameInMaps; break; }
            pos = eol + 1;
        }
    }

    const std::string prefix = own_prefix(maps);
    MemReader mem;
    bool anon_rwx = false;
    for (const Mapping& m : maps) {
        if (!m.x) continue;
        const bool file_backed = !m.path.empty() && m.path[0] == '/';
        if (file_backed && is_untrusted_exec_path(m.path, prefix)) flags |= kUntrustedPath;
        if (starts_with(m.path, "/memfd:") && !contains(m.path, "jit")) flags |= kMemfdExec;
        if (m.w && !file_backed && !is_runtime_anon(m.path)) anon_rwx = true;

        if (!file_backed || !is_code_file(m.path)) continue;
        if (!prefix.empty() && starts_with(m.path, prefix.c_str())) {
            if (compare_with_file(m, mem, 8u * 1024 * 1024) > 0) flags |= kOwnCodePatched;
        } else if (is_system_path(m.path) && is_libc_core(m.path)) {
            if (compare_with_file(m, mem, 4u * 1024 * 1024) > 0) flags |= kSystemCodePatched;
        }
    }
    if (anon_rwx) flags |= kAnonRwx;

    if (any_hooked_entry(mem)) flags |= kHookTrampoline;
    if (frida_handshake_answers(g_frida_port)) flags |= kFridaPort;
    return flags;
}

// ---------------------------------------------------------------------------------------------
// Estado, travas e reavaliação contínua
// ---------------------------------------------------------------------------------------------
pthread_mutex_t g_lock = PTHREAD_MUTEX_INITIALIZER;
uint32_t g_latched = 0;
uint32_t g_last_scan = 0;
uint32_t g_exposed = 0;
int64_t g_last_scan_ms = -1000000;
uint64_t g_seed = 0;
bool g_seeded = false;
bool g_watchdog_started = false;
int64_t g_cache_ms = 1500;       // alterado só pelos testes de host

// Reaproveita a varredura por poucos segundos: a chamada do Kotlin não custa a cada quadro, mas
// também não dá para trocar o resultado por muito tempo.
uint32_t evaluate(bool signature_valid) {
    pthread_mutex_lock(&g_lock);
    const int64_t now = now_ms();
    if (now - g_last_scan_ms > g_cache_ms) {
        g_last_scan = scan_environment();
        g_last_scan_ms = now;
        g_latched |= g_last_scan & kLatchMask;
    }
    uint32_t flags = g_last_scan | g_latched;
    pthread_mutex_unlock(&g_lock);
    if (!signature_valid) flags |= kSignatureInvalid;
    return flags;
}

uint64_t fmix(uint64_t z) {
    z = (z ^ (z >> 30)) * 0xBF58476D1CE4E5B9ULL;
    z = (z ^ (z >> 27)) * 0x94D049BB133111EBULL;
    return z ^ (z >> 31);
}

// Cookie devolvido ao Kotlin: depende do nonce da chamada, da semente do processo e do veredito.
// O Kotlin (NativeGuard.expectedCookie) repete a mesma conta.
uint64_t cookie(uint64_t seed, uint64_t nonce, uint64_t ok) {
    uint64_t h = fmix(seed ^ 0x9E3779B97F4A7C15ULL);
    h = fmix(h ^ nonce);
    return fmix(h ^ (ok + 0xD1B54A32D192ED03ULL));
}

void* watchdog(void*) {
    uint64_t state = fmix(static_cast<uint64_t>(now_ms()) ^ g_seed);
    for (;;) {
        state = fmix(state + 0x9E3779B97F4A7C15ULL);
        timespec pause{static_cast<time_t>(8 + (state % 17)), 0};   // 8–24 s, imprevisível
        while (nanosleep(&pause, &pause) == -1 && errno == EINTR) {}
        const uint32_t scan = scan_environment();
        pthread_mutex_lock(&g_lock);
        g_last_scan = scan;
        g_last_scan_ms = now_ms();
        g_latched |= scan & kLatchMask;
        pthread_mutex_unlock(&g_lock);
    }
    return nullptr;
}

void JNICALL native_init(JNIEnv*, jobject, jlong seed) {
    pthread_mutex_lock(&g_lock);
    const bool first = !g_seeded;
    if (first) { g_seed = static_cast<uint64_t>(seed); g_seeded = true; }   // só a primeira semente vale
    const bool start = first && !g_watchdog_started;
    if (start) g_watchdog_started = true;
    pthread_mutex_unlock(&g_lock);
    if (start) {
        pthread_t thread;
        pthread_attr_t attr;
        pthread_attr_init(&attr);
        pthread_attr_setdetachstate(&attr, PTHREAD_CREATE_DETACHED);
        pthread_create(&thread, &attr, watchdog, nullptr);
        pthread_attr_destroy(&attr);
    }
}

jlong JNICALL native_evaluate(JNIEnv*, jobject, jlong nonce, jboolean signature_valid) {
    pthread_mutex_lock(&g_lock);
    const bool seeded = g_seeded;
    const uint64_t seed = g_seed;
    pthread_mutex_unlock(&g_lock);
    const uint32_t flags = evaluate(signature_valid == JNI_TRUE);
    const bool ok = seeded && !is_blocked(flags);
    pthread_mutex_lock(&g_lock);
    g_exposed = flags;
    pthread_mutex_unlock(&g_lock);
    return static_cast<jlong>(cookie(seed, static_cast<uint64_t>(nonce), ok ? 1 : 0));
}

// Informativo (relatório e diagnóstico); a decisão de confiança vem do cookie.
jint JNICALL native_flags(JNIEnv*, jobject) {
    pthread_mutex_lock(&g_lock);
    const uint32_t value = g_exposed;
    pthread_mutex_unlock(&g_lock);
    return static_cast<jint>(value);
}

JNINativeMethod methods[] = {
    {const_cast<char*>("nativeInit"), const_cast<char*>("(J)V"), reinterpret_cast<void*>(native_init)},
    {const_cast<char*>("nativeEvaluate"), const_cast<char*>("(JZ)J"), reinterpret_cast<void*>(native_evaluate)},
    {const_cast<char*>("nativeFlags"), const_cast<char*>("()I"), reinterpret_cast<void*>(native_flags)},
};

}  // namespace

extern "C" JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM* vm, void*) {
    JNIEnv* env = nullptr;
    if (vm->GetEnv(reinterpret_cast<void**>(&env), JNI_VERSION_1_6) != JNI_OK) {
        return JNI_ERR;
    }

    jclass guard_class = env->FindClass("com/example/security/NativeGuard");
    if (guard_class == nullptr) return JNI_ERR;

    const jint result = env->RegisterNatives(
        guard_class,
        methods,
        static_cast<jint>(sizeof(methods) / sizeof(methods[0]))
    );
    env->DeleteLocalRef(guard_class);

    return result == JNI_OK ? JNI_VERSION_1_6 : JNI_ERR;
}
