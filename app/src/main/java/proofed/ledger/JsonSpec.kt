package proofed.ledger

import org.json.JSONArray
import org.json.JSONObject

/**
 * Parsed json-render spec. The client draws this tree and does not decide
 * which controls exist or whether they are enabled.
 */
data class JsonSpec(
    val root: String,
    val elements: Map<String, JsonElement>,
) {
    fun element(id: String): JsonElement? = elements[id]

    fun allText(): List<String> = elements.values.flatMap { it.textBits() }

    fun allButtons(): List<JsonButton> =
        elements.values.mapNotNull { it.asButton() }

    fun allSliders(): List<JsonSlider> =
        elements.values.mapNotNull { it.asSlider() }

    fun hasType(type: String): Boolean = elements.values.any { it.type == type }

    fun types(): Set<String> = elements.values.map { it.type }.toSet()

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
        listOf("text", "title", "label", "message", "description", "poster", "overlay").forEach { key ->
            if (props.has(key) && !props.isNull(key)) {
                bits += props.optString(key)
            }
        }
        return bits.filter { it.isNotEmpty() }
    }

    fun asButton(): JsonButton? {
        if (type != "Button") return null
        val tapId = pressTapId ?: return null
        return JsonButton(
            caption = props.optString("label"),
            enabled = !props.optBoolean("disabled", false),
            tapId = tapId,
        )
    }

    fun asSlider(): JsonSlider? {
        if (type != "Slider") return null
        val sliderId = changeSliderId ?: return null
        return JsonSlider(
            sliderId = sliderId,
            caption = props.optString("label"),
            value = props.optLong("value"),
            min = props.optLong("min"),
            max = props.optLong("max"),
        )
    }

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
                type = raw.getString("type"),
                props = raw.optJSONObject("props") ?: JSONObject(),
                children = children,
                pressTapId = pressParams?.optLongOrNull("tapId"),
                changeFieldId = changeParams?.optLongOrNull("fieldId"),
                changeSliderId = changeParams?.optLongOrNull("sliderId"),
            )
        }
    }
}

data class JsonButton(
    val caption: String,
    val enabled: Boolean,
    val tapId: Long,
)

data class JsonSlider(
    val sliderId: Long,
    val caption: String,
    val value: Long,
    val min: Long,
    val max: Long,
)

private fun JSONObject.optLongOrNull(key: String): Long? =
    if (has(key) && !isNull(key)) optLong(key) else null
