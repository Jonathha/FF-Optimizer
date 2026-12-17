// Teste de host da lógica nativa. Não substitui teste em aparelho Android real.
#define IG_HOST_TEST 1
#include "../../main/cpp/integrity_guard.cpp"

#include <netinet/tcp.h>
#include <sys/mman.h>
#include <sys/ptrace.h>
#include <sys/wait.h>
#include <thread>
#include <iostream>

static int failures = 0;
#define CHECK(cond, name) do { bool ok_ = (cond); std::cout << (ok_ ? "OK    " : "FALHA ") << name << "\n"; if (!ok_) ++failures; } while (0)

static uint32_t fresh() { g_cache_ms = -1; return scan_environment(); }

static void patch(void* addr, const unsigned char* bytes, size_t n) {
    long page = sysconf(_SC_PAGESIZE);
    uintptr_t base = reinterpret_cast<uintptr_t>(addr) & ~(page - 1);
    mprotect(reinterpret_cast<void*>(base), page * 2, PROT_READ | PROT_WRITE | PROT_EXEC);
    std::memcpy(addr, bytes, n);
}

int main() {
    // 0. Caminhos do armazenamento adotado: somente o código do próprio pacote é confiável.
    const std::string adopted_apk = "/mnt/expand/ABCD/app/~~token/com.example-xyz/base.apk";
    const std::string adopted_lib = adopted_apk + "!/lib/arm64/libintegrity_guard.so";
    CHECK(belongs_to_own_install(adopted_lib, adopted_apk), "biblioteca do próprio APK em /mnt/expand é reconhecida");
    CHECK(!is_untrusted_exec_path(adopted_lib, adopted_apk), "biblioteca do próprio APK em /mnt/expand não é bloqueada");
    CHECK(is_untrusted_exec_path("/mnt/expand/ABCD/app/other.apk!/lib/arm64/payload.so", adopted_apk),
          "código de outro APK em /mnt/expand continua não confiável");
    const std::string adopted_asec = "/mnt/asec/com.example-xyz-1/pkg.apk";
    CHECK(!is_untrusted_exec_path(adopted_asec, adopted_asec), "APK próprio em /mnt/asec é reconhecido");
    CHECK(is_untrusted_exec_path("/mnt/asec/other-1/other.apk", adopted_asec),
          "APK de outro pacote em /mnt/asec continua não confiável");

    // 1. Linha de base: um processo limpo não pode ser bloqueado.
    uint32_t base = fresh();
    std::cout << "base flags=0x" << std::hex << base << std::dec << " score=" << score_of(base) << "\n";
    CHECK(!is_blocked(base), "processo limpo não é bloqueado");

    // 2. Thread típica do agente (nome visível só em /proc/self/task/*/status).
    std::thread agent([] { pthread_setname_np(pthread_self(), "gum-js-loop"); sleep(1); });
    usleep(200000);
    uint32_t f = fresh();
    CHECK((f & kFridaThread) && is_blocked(f), "thread gum-js-loop detectada");
    agent.join();

    // 3. gmain + gdbus sozinhos pesam 2: não bloqueiam; somados a outro sinal fraco, bloqueiam.
    std::thread g1([] { pthread_setname_np(pthread_self(), "gmain"); sleep(1); });
    std::thread g2([] { pthread_setname_np(pthread_self(), "gdbus"); sleep(1); });
    usleep(200000);
    f = fresh();
    CHECK((f & kGlibThreads) && !is_blocked(f), "gmain+gdbus isolados não bloqueiam");
    CHECK(is_blocked(f | kAnonRwx), "gmain+gdbus + página rwx bloqueiam");
    g1.join(); g2.join();

    // 4. Servidor que responde ao handshake do Frida (porta alternativa só no teste).
    int srv = socket(AF_INET, SOCK_STREAM, 0);
    int one = 1; setsockopt(srv, SOL_SOCKET, SO_REUSEADDR, &one, sizeof one);
    sockaddr_in a{}; a.sin_family = AF_INET; a.sin_addr.s_addr = htonl(INADDR_LOOPBACK); a.sin_port = 0;
    bind(srv, (sockaddr*)&a, sizeof a); listen(srv, 4);
    socklen_t al = sizeof a; getsockname(srv, (sockaddr*)&a, &al);
    std::thread server([&] {
        int c = accept(srv, nullptr, nullptr);
        char buf[16]; recv(c, buf, sizeof buf, 0);
        const char* reply = "REJECTED anonymous\r\n"; send(c, reply, strlen(reply), 0);
        close(c);
    });
    g_frida_port = ntohs(a.sin_port);
    f = fresh();
    CHECK((f & kFridaPort) && is_blocked(f), "handshake do servidor Frida detectado");
    server.join(); close(srv);
    // porta aberta que NÃO fala o protocolo não é sinal
    int srv2 = socket(AF_INET, SOCK_STREAM, 0);
    bind(srv2, (sockaddr*)&(a.sin_port = 0, a), sizeof a); listen(srv2, 4);
    getsockname(srv2, (sockaddr*)&a, &al); g_frida_port = ntohs(a.sin_port);
    f = fresh();
    CHECK(!(f & kFridaPort), "porta aberta sem handshake não é sinal");
    close(srv2); g_frida_port = 1;

    // 5. Código da própria biblioteca alterado em memória.
    unsigned char saved = *reinterpret_cast<unsigned char*>(&ig_anchor);
    unsigned char changed = saved ^ 0xFF;
    patch(reinterpret_cast<void*>(&ig_anchor), &changed, 1);
    f = fresh();
    CHECK((f & kOwnCodePatched) && is_blocked(f), "alteração no código do próprio app detectada");
    patch(reinterpret_cast<void*>(&ig_anchor), &saved, 1);

    // 6. Hook inline em função da libc: trampolim + divergência do disco. Latch preserva o sinal.
    void* target = dlsym(RTLD_DEFAULT, "abort");
    unsigned char original[16]; std::memcpy(original, target, 16);
    unsigned char hook[14] = {0xFF, 0x25, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8};
    patch(target, hook, sizeof hook);
    f = fresh();
    CHECK(f & kHookTrampoline, "trampolim de hook no prólogo detectado");
    CHECK(f & kSystemCodePatched, "libc alterada em relação ao arquivo detectada");
    CHECK(is_blocked(f), "hook na libc (trampolim + divergência) bloqueia");
    patch(target, original, 16);
    f = fresh();
    CHECK(!(f & (kHookTrampoline | kSystemCodePatched)), "libc restaurada deixa de sinalizar");

    // 7. Latch + cookie: o veredito não volta a "limpo" e não é um boolean forjável.
    g_cache_ms = -1; g_last_scan_ms = -1000000;
    native_init(nullptr, nullptr, 0x1234567890ABCDEFLL);
    jlong nonce = 0x0F0E0D0C0B0A0908LL;
    jlong good = native_evaluate(nullptr, nullptr, nonce, JNI_TRUE);
    CHECK((uint64_t)good == cookie(0x1234567890ABCDEFULL, (uint64_t)nonce, 1), "cookie de processo limpo confere");
    CHECK((uint64_t)native_evaluate(nullptr, nullptr, nonce, JNI_FALSE) == cookie(0x1234567890ABCDEFULL, (uint64_t)nonce, 0),
          "assinatura inválida produz cookie de bloqueio");
    CHECK((uint64_t)good != cookie(0x1234567890ABCDEFULL, (uint64_t)nonce + 1, 1), "cookie muda com o nonce");
    std::thread late([] { pthread_setname_np(pthread_self(), "gum-js-loop"); usleep(600000); });
    usleep(200000);
    g_last_scan_ms = -1000000;
    CHECK((uint64_t)native_evaluate(nullptr, nullptr, nonce, JNI_TRUE) == cookie(0x1234567890ABCDEFULL, (uint64_t)nonce, 0), "agente detectado bloqueia via JNI");
    late.join();
    g_last_scan_ms = -1000000;
    CHECK((uint64_t)native_evaluate(nullptr, nullptr, nonce, JNI_TRUE) == cookie(0x1234567890ABCDEFULL, (uint64_t)nonce, 0), "sinal conclusivo permanece travado");
    std::cout << "PARITY cookie(123456789,987654321,1)=" << cookie(123456789ULL, 987654321ULL, 1) << "\n";

    // 8. Tracer real (ptrace); pulado se o ambiente proibir.
    int fds[2]; pipe(fds);
    pid_t pid = fork();
    if (pid == 0) {
        if (ptrace(PTRACE_TRACEME, 0, 0, 0) != 0) _exit(90);
        raise(SIGSTOP);
        uint32_t flags = scan_threads_and_tracer();
        write(fds[1], &flags, sizeof flags);
        _exit(0);
    }
    int st = 0; waitpid(pid, &st, 0);
    if (WIFEXITED(st) && WEXITSTATUS(st) == 90) { std::cout << "PULADO ptrace indisponível\n"; }
    else {
        ptrace(PTRACE_CONT, pid, 0, 0);
        uint32_t flags = 0; read(fds[0], &flags, sizeof flags);
        waitpid(pid, &st, 0);
        CHECK(flags & kTracer, "TracerPid diferente de zero detectado");
    }
    std::cout << (failures ? "RESULTADO: FALHAS\n" : "RESULTADO: tudo certo\n");
    return failures ? 1 : 0;
}
