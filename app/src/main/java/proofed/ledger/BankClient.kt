package proofed.ledger

import Checker.Event_Edit
import Checker.Event_Slide
import Checker.Event_Tap
import Checker.Gate
import dafny.DafnySequence
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.math.BigInteger
import java.net.HttpURLConnection
import java.net.URL
import java.nio.charset.StandardCharsets

/**
 * General runner. It fetches json-render JSON from the mock server,
 * asks Dafny to accept the screen, and sends tap, edit, and slider
 * events through the same check-then-apply path.
 *
 * The mock server and the network are unproved.
 */
class BankClient(
    private val baseUrl: String = defaultBaseUrl(),
) {
    private val gate: Gate = Gate().also { it.__ctor() }
    private var lastJson: String = ""
    var lastRejection: String? = null
        private set

    fun screenJson(): String = lastJson

    fun screen(): JsonSpec =
        if (lastJson.isEmpty()) JsonSpec("page", emptyMap()) else JsonSpec.parse(lastJson)

    fun load(): JsonSpec {
        val json = get("/screen")
        return accept(json)
    }

    fun tap(tapId: Long): JsonSpec = run(Event_Tap(BigInteger.valueOf(tapId)), tapBody(tapId))

    fun edit(fieldId: Long, text: String): JsonSpec =
        run(Event_Edit(BigInteger.valueOf(fieldId), DafnySequence.asUnicodeString(text)), editBody(fieldId, text))

    fun slide(sliderId: Long, value: Long): JsonSpec =
        run(
            Event_Slide(BigInteger.valueOf(sliderId), BigInteger.valueOf(value)),
            slideBody(sliderId, value),
        )

    private fun run(event: Checker.Event, body: String): JsonSpec {
        lastRejection = null
        return try {
            if (!gate.ready) {
                load()
            }
            val checked = gate.Check(event)
            if (!checked.dtor_ok()) {
                lastRejection = checked.dtor_reason().verbatimString()
                return screen()
            }
            val json = post("/event", body)
            val accepted = accept(json)
            if (lastRejection == null) {
                gate.Apply(event)
            }
            accepted
        } catch (error: Exception) {
            lastRejection = "The mock server did not answer."
            screen()
        }
    }

    private fun accept(json: String): JsonSpec {
        val result = gate.AcceptScreen(DafnySequence.asUnicodeString(json))
        if (!result.dtor_ok()) {
            lastRejection = result.dtor_reason().verbatimString()
            return if (lastJson.isEmpty()) JsonSpec("page", emptyMap()) else JsonSpec.parse(lastJson)
        }
        lastJson = json
        lastRejection = null
        return JsonSpec.parse(json)
    }

    private fun get(path: String): String = request("GET", path, null)

    private fun post(path: String, body: String): String = request("POST", path, body)

    private fun request(method: String, path: String, body: String?): String {
        val connection = URL(baseUrl + path).openConnection() as HttpURLConnection
        connection.requestMethod = method
        connection.connectTimeout = 8000
        connection.readTimeout = 8000
        if (body != null) {
            connection.doOutput = true
            connection.setRequestProperty("Content-Type", "application/json")
            OutputStreamWriter(connection.outputStream, StandardCharsets.UTF_8).use { it.write(body) }
        }
        val stream = if (connection.responseCode in 200..299) connection.inputStream else connection.errorStream
        return BufferedReader(InputStreamReader(stream, StandardCharsets.UTF_8)).use { it.readText() }
    }

    fun loadOrKeep(): JsonSpec {
        return try {
            load()
        } catch (error: Exception) {
            lastRejection = "The mock server did not answer."
            if (lastJson.isEmpty()) JsonSpec("page", emptyMap()) else JsonSpec.parse(lastJson)
        }
    }

    companion object {
        fun defaultBaseUrl(): String =
            System.getProperty("proofed.mock")
                ?: System.getenv("PROOFED_MOCK")
                ?: "http://10.0.2.2:8765"

        private fun tapBody(tapId: Long) = """{"kind":"tap","tapId":$tapId}"""

        private fun editBody(fieldId: Long, text: String): String {
            val escaped = text.replace("\\", "\\\\").replace("\"", "\\\"")
            return """{"kind":"edit","fieldId":$fieldId,"text":"$escaped"}"""
        }

        private fun slideBody(sliderId: Long, value: Long) =
            """{"kind":"slide","sliderId":$sliderId,"value":$value}"""
    }
}
