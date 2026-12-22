package proofed.ledger

import org.json.JSONArray
import org.json.JSONObject

/**
 * Parsed json-render spec of the client primitives. The client draws
 * Stack, Overlay, Text, Image, Button, List, Field, and Slider. It does
 * not case on bank screen names.
 */
data class JsonSpec(
    val root: String,
    val elements: Map<String, JsonElement>,
) {
    fun element(id: String): JsonElement? = elements[id]

    fun allText(): List<String> = elements.values.flatMap { it.textBits() }

    companion object {
        fun parse(json: String): JsonSpec {
            val rootObject = JSONObject(json)
            val root = rootObject.getString("root")
            val rawElements = rootObject.getJSONObject("elements")
            val elements = mutableMapOf<String, JsonElement>()
            val keys = rawElements.keys()
            while (keys.hasNext()) {
                val id = keys.next()
                elements[id] = JsonElement.parse(rawElements.getJSONObject(id))
            }
            return JsonSpec(root, elements)
        }
    }
}

data class JsonElement(
    val type: String,
    val props: JSONObject,
    val children: List<String>,
    val pressTapId: Long?,
    val changeFieldId: Long?,
    val changeSliderId: Long?,
) {
    fun textBits(): List<String> {
        val bits = mutableListOf<String>()
        listOf("text", "title", "label", "message", "description").forEach { key ->
            if (props.has(key) && !props.isNull(key)) {
                bits += props.optString(key)
            }
        }
        return bits.filter { it.isNotEmpty() }
    }

    val disabled: Boolean get() = props.optBoolean("disabled", false)

    companion object {
        fun parse(raw: JSONObject): JsonElement {
            val childrenJson = raw.optJSONArray("children") ?: JSONArray()
            val children = (0 until childrenJson.length()).map { childrenJson.getString(it) }
            val on = raw.optJSONObject("on")
            val press = on?.optJSONObject("press")
            val change = on?.optJSONObject("change")
            val pressParams = press?.optJSONObject("params")
            val changeParams = change?.optJSONObject("params")
            return JsonElement(
                type = raw.optString("type"),
                props = raw.optJSONObject("props") ?: JSONObject(),
                children = children,
                pressTapId = pressParams?.optLongOrNull("tapId"),
                changeFieldId = changeParams?.optLongOrNull("fieldId"),
                changeSliderId = changeParams?.optLongOrNull("sliderId"),
            )
        }
    }
}

private fun JSONObject.optLongOrNull(key: String): Long? =
    if (has(key) && !isNull(key)) optLong(key) else null
