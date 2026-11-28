package dev.ddlinux.app.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL

data class LinuxApp(val id: String, val name: String, val summary: String, val developer: String?, val iconUrl: String?, val verified: Boolean)

object FlathubCatalog {
    private const val SEARCH_URL = "https://flathub.org/api/v2/search"
    suspend fun search(query: String): List<LinuxApp> = withContext(Dispatchers.IO) {
        val payload = JSONObject().put("query", query.trim())
            .put("filters", JSONArray().put(JSONObject().put("filterType", "arches").put("value", "aarch64")))
            .put("hits_per_page", 40).put("page", 1)
        val connection = (URL(SEARCH_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"; connectTimeout = 15000; readTimeout = 20000; doOutput = true
            setRequestProperty("Accept", "application/json")
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("User-Agent", "ddLinux/0.2.0 (Android)")
        }
        try {
            connection.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
            val code = connection.responseCode
            if (code !in 200..299) throw IllegalStateException("Flathub respondeu HTTP $code")
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            val hits = JSONObject(body).optJSONArray("hits") ?: return@withContext emptyList()
            buildList {
                for (i in 0 until hits.length()) {
                    val item = hits.optJSONObject(i) ?: continue
                    val arches = item.optJSONArray("arches")
                    if (arches != null && (0 until arches.length()).none { arches.optString(it) == "aarch64" }) continue
                    val id = item.optString("app_id")
                    if (id.isBlank()) continue
                    add(LinuxApp(id, item.optString("name", id), item.optString("summary"),
                        item.optString("developer_name").takeIf { it.isNotBlank() && it != "null" },
                        item.optString("icon").takeIf { it.startsWith("https://") },
                        item.optBoolean("verification_verified")))
                }
            }
        } finally { connection.disconnect() }
    }
}
