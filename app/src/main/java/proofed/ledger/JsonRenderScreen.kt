package proofed.ledger

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

/**
 * Fixed renderer. It draws Stack, Overlay, Text, Image, Button, List,
 * Field, and Slider. Unknown types are skipped. A new component is JSON
 * made from those primitives.
 *
 * Slider is not an Orchard primitive. A typed Field is not a slider, so
 * the bank range controls use a real Slider.
 */
@Composable
fun JsonRenderScreen(
    spec: JsonSpec,
    rejection: String?,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!rejection.isNullOrEmpty()) {
                Text(
                    rejection,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            if (spec.element(spec.root) == null) {
                Text("The screen JSON has no root element.")
            } else {
                RenderElement(spec, spec.root, rejection, onTap, onEdit, onSlide)
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun RenderElement(
    spec: JsonSpec,
    id: String,
    rejection: String?,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val element = spec.element(id) ?: return
    if (element.props.has("visible") && !element.props.optBoolean("visible", true)) return
    when (element.type) {
        "Stack" -> StackPrimitive(spec, element, rejection, onTap, onEdit, onSlide)
        "Overlay" -> OverlayPrimitive(spec, element, rejection, onTap, onEdit, onSlide)
        "Text" -> TextPrimitive(element)
        "Image" -> ImagePrimitive(element)
        "Button" -> ButtonPrimitive(element, onTap)
        "List" -> ListPrimitive(spec, element, rejection, onTap, onEdit, onSlide)
        "Field" -> FieldPrimitive(element, onEdit)
        "Slider" -> SliderPrimitive(element, rejection, onSlide)
        else -> Unit
    }
}

@Composable
private fun StackPrimitive(
    spec: JsonSpec,
    element: JsonElement,
    rejection: String?,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val gap = gapDp(element.props.optString("gap", "md"))
    val horizontal = element.props.optString("direction") == "horizontal"
    val selected = element.props.optString("style") == "selected"
    val card = element.props.optString("style") == "plain" || selected
    val tapId = element.pressTapId
    val content: @Composable () -> Unit = {
        if (horizontal) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(gap),
                verticalAlignment = if (element.props.optString("align") == "center") {
                    Alignment.CenterVertically
                } else {
                    Alignment.Top
                },
            ) {
                element.children.forEach { child ->
                    Box(modifier = Modifier.weight(1f)) {
                        RenderElement(spec, child, rejection, onTap, onEdit, onSlide)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(gap),
            ) {
                element.children.forEach { child ->
                    RenderElement(spec, child, rejection, onTap, onEdit, onSlide)
                }
            }
        }
    }
    val modifier = Modifier
        .fillMaxWidth()
        .then(if (tapId != null) Modifier.clickable { onTap(tapId) } else Modifier)
    if (card) {
        Surface(
            modifier = modifier,
            shape = RoundedCornerShape(12.dp),
            color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
        ) {
            Box(Modifier.padding(10.dp)) { content() }
        }
    } else {
        Box(modifier) { content() }
    }
}

@Composable
private fun OverlayPrimitive(
    spec: JsonSpec,
    element: JsonElement,
    rejection: String?,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        element.children.forEach { child ->
            val place = spec.element(child)?.props?.optString("place").orEmpty()
            val align = when (place) {
                "topStart" -> Alignment.TopStart
                "topEnd" -> Alignment.TopEnd
                "bottomStart" -> Alignment.BottomStart
                "bottomEnd" -> Alignment.BottomEnd
                "center" -> Alignment.Center
                else -> Alignment.TopStart
            }
            Box(modifier = Modifier.align(align).fillMaxWidth()) {
                RenderElement(spec, child, rejection, onTap, onEdit, onSlide)
            }
        }
    }
}

@Composable
private fun TextPrimitive(element: JsonElement) {
    val text = element.props.optString("text")
    if (text.isEmpty()) return
    Text(
        text,
        style = when (element.props.optString("style", "body")) {
            "title" -> MaterialTheme.typography.titleLarge
            "caption" -> MaterialTheme.typography.labelMedium
            "price" -> MaterialTheme.typography.titleSmall
            else -> MaterialTheme.typography.bodyMedium
        },
    )
}

@Composable
private fun ImagePrimitive(element: JsonElement) {
    val key = element.props.optString("image")
    val frame = element.props.optString("frame", "card")
    val modifier = when (frame) {
        "hero" -> Modifier.fillMaxWidth().height(140.dp)
        "thumb" -> Modifier.size(40.dp)
        "square" -> Modifier.fillMaxWidth().aspectRatio(1f)
        else -> Modifier.fillMaxWidth().height(96.dp)
    }
    Box(
        modifier = modifier.background(Color(0xFFD9E2EC), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(if (key.isEmpty()) "" else key, style = MaterialTheme.typography.titleSmall)
    }
}

@Composable
private fun ButtonPrimitive(element: JsonElement, onTap: (Long) -> Unit) {
    val tapId = element.pressTapId
    val enabled = tapId != null && element.props.optBoolean("enabled", true) && !element.disabled
    val caption = element.props.optString("label")
    val quiet = element.props.optString("style") == "quiet"
    val round = caption.length in 1..2
    val click = { if (tapId != null) onTap(tapId) }
    if (round) {
        Button(
            onClick = click,
            enabled = enabled,
            modifier = Modifier.size(40.dp),
            shape = CircleShape,
        ) { Text(caption) }
    } else if (quiet) {
        OutlinedButton(
            onClick = click,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(caption, maxLines = 1) }
    } else {
        Button(
            onClick = click,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(caption) }
    }
}

@Composable
private fun ListPrimitive(
    spec: JsonSpec,
    element: JsonElement,
    rejection: String?,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val horizontal = element.props.optString("direction") == "horizontal"
    if (horizontal) {
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            element.children.forEach { child ->
                RenderElement(spec, child, rejection, onTap, onEdit, onSlide)
            }
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            element.children.forEach { child ->
                RenderElement(spec, child, rejection, onTap, onEdit, onSlide)
            }
        }
    }
}

@Composable
private fun FieldPrimitive(
    element: JsonElement,
    onEdit: (Long, String) -> Unit,
) {
    val fieldId = element.changeFieldId
    val value = element.props.opt("value")?.toString().orEmpty()
    OutlinedTextField(
        value = value,
        onValueChange = { text ->
            if (fieldId != null) {
                onEdit(fieldId, text)
            }
        },
        modifier = Modifier.fillMaxWidth(),
        label = {
            val placeholder = element.props.optString("placeholder")
            if (placeholder.isNotEmpty()) Text(placeholder)
        },
        singleLine = true,
    )
}

@Composable
private fun SliderPrimitive(
    element: JsonElement,
    rejection: String?,
    onSlide: (Long, Long) -> Unit,
) {
    val sliderId = element.changeSliderId ?: return
    val minimum = element.props.optLong("min", 0).toFloat()
    val maximum = element.props.optLong("max", 0).toFloat()
    val start = element.props.optLong("value", 0).toFloat()
    var current by remember(sliderId, start, minimum, maximum) { mutableFloatStateOf(start) }
    LaunchedEffect(sliderId, start, rejection) {
        current = start
    }
    val label = element.props.optString("label").ifEmpty { "Value" }
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("$label: ${current.roundToInt()}", style = MaterialTheme.typography.bodyMedium)
        Slider(
            value = current.coerceIn(minimum, maximum.coerceAtLeast(minimum)),
            onValueChange = { current = it },
            onValueChangeFinished = { onSlide(sliderId, current.roundToInt().toLong()) },
            valueRange = minimum..maximum.coerceAtLeast(minimum),
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            "${minimum.roundToInt()} to ${maximum.roundToInt()}",
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

private fun gapDp(gap: String) = when (gap) {
    "sm" -> 4.dp
    "lg" -> 12.dp
    else -> 8.dp
}
