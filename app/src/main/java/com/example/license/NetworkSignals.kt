package com.example.license

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import org.json.JSONArray
import org.json.JSONObject
import java.net.Inet4Address
import java.net.NetworkInterface

/**
 * Sinais de rede observados localmente, enviados dentro do relatório cifrado (`net`).
 *
 * Formato esperado pelo Worker: { v: 1, flags, transport, changes, addrs }.
 * São auto-relatados: o Worker só os usa para reforçar a análise da conexão que ele próprio observa.
 * Nunca lança exceção; se algo falhar, devolve `UNAVAILABLE`.
 */
internal object NetworkSignals {
    // Mesmos bits de NET_FLAG em src/worker/report.ts.
    private const val VPN_ACTIVE = 1
    private const val PROXY = 2
    private const val TUNNEL_INTERFACE = 4
    private const val VPN_SEEN = 8
    private const val CHANGED = 16
    private const val UNAVAILABLE = 32
    private const val DNS_CUSTOM = 64
    private const val PRIVATE_DNS = 128

    private const val MAX_ADDRS = 4
    private const val MAX_CHANGES = 10000
    private val TUNNEL_PREFIXES = listOf("tun", "tap", "ppp", "wg", "ipsec", "utun")

    @Volatile private var lastNetworkId: Long? = null
    @Volatile private var changes = 0

    fun collect(context: Context): JSONObject {
        var flags = 0
        var transport = "none"
        val addrs = ArrayList<String>()
        try {
            val cm = context.applicationContext.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            val active = cm?.activeNetwork
            if (cm == null || active == null) {
                flags = flags or UNAVAILABLE
            } else {
                val caps = cm.getNetworkCapabilities(active)
                transport = transportOf(caps)
                if (caps?.hasTransport(NetworkCapabilities.TRANSPORT_VPN) == true) flags = flags or VPN_ACTIVE

                val id = active.networkHandleCompat()
                val previous = lastNetworkId
                if (previous != null && previous != id) {
                    changes = minOf(changes + 1, MAX_CHANGES)
                    flags = flags or CHANGED
                }
                lastNetworkId = id

                val link = cm.getLinkProperties(active)
                if (link != null) {
                    if (link.httpProxy != null) flags = flags or PROXY
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P && link.isPrivateDnsActive) flags = flags or PRIVATE_DNS
                    for (dns in link.dnsServers) {
                        if (dns.isLoopbackAddress || dns.isAnyLocalAddress) continue
                        if (!dns.isSiteLocalAddress && !dns.isLinkLocalAddress && !isCgnat(dns)) flags = flags or DNS_CUSTOM
                        val text = dns.hostAddress?.substringBefore('%').orEmpty()
                        if (text.isNotEmpty() && addrs.size < MAX_ADDRS) addrs.add(text)
                    }
                }
                @Suppress("DEPRECATION")
                for (network in cm.allNetworks) {
                    if (cm.getNetworkCapabilities(network)?.hasTransport(NetworkCapabilities.TRANSPORT_VPN) == true) {
                        flags = flags or VPN_SEEN
                    }
                }
            }
            if (!System.getProperty("http.proxyHost").isNullOrBlank() || !System.getProperty("https.proxyHost").isNullOrBlank()) {
                flags = flags or PROXY
            }
            if (hasTunnelInterface()) flags = flags or TUNNEL_INTERFACE
        } catch (_: Throwable) {
            flags = flags or UNAVAILABLE
        }
        return JSONObject()
            .put("v", 1)
            .put("flags", flags)
            .put("transport", transport)
            .put("changes", changes)
            .put("addrs", JSONArray(addrs))
    }

    private fun transportOf(caps: NetworkCapabilities?): String = when {
        caps == null -> "none"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "wifi"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "cellular"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "ethernet"
        else -> "other"
    }

    // 100.64.0.0/10 (CGNAT): comum em operadoras, não indica DNS personalizado.
    private fun isCgnat(address: java.net.InetAddress): Boolean {
        if (address !is Inet4Address) return false
        val b = address.address
        return (b[0].toInt() and 0xFF) == 100 && (b[1].toInt() and 0xC0) == 64
    }

    private fun hasTunnelInterface(): Boolean = try {
        NetworkInterface.getNetworkInterfaces()?.toList().orEmpty().any { nif ->
            nif.isUp && TUNNEL_PREFIXES.any { nif.name.startsWith(it) }
        }
    } catch (_: Throwable) {
        false
    }

    private fun android.net.Network.networkHandleCompat(): Long =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) networkHandle else hashCode().toLong()
}
