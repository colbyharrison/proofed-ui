package proofed.ledger

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Thin Compose renderer for the json-render catalog this demo uses.
 * A new screen is a new JSON tree of these named components.
 *
 * Catalog: Stack, Grid, Card, Heading, Text, Badge, Progress, Button,
 * Input, Slider, Drawer, Separator, Alert, Video.
 *
 * When a Video is marked playing, this file animates a local bar.
 * Those frames are not in the JSON and are not proved.
 */
@Composable
fun JsonRenderScreen(
    spec: JsonSpec,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val root = spec.element(spec.root)
    val drawerId = root?.children?.firstOrNull { spec.element(it)?.type == "Drawer" }
        ?: spec.elements.entries.firstOrNull { it.value.type == "Drawer" }?.key
    Box(modifier = Modifier.fillMaxSize()) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (root == null) {
                    Text("The screen JSON has no root element.")
                } else {
                    RenderElement(spec, spec.root, onTap, onEdit, onSlide, skipDrawer = true)
                }
                Spacer(Modifier.height(24.dp))
            }
        }
        drawerId?.let { id ->
            RenderDrawer(spec, id, onTap, onEdit, onSlide)
        }
    }
}

@Composable
private fun RenderElement(
    spec: JsonSpec,
    id: String,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
    skipDrawer: Boolean,
) {
    val element = spec.element(id) ?: return
    if (skipDrawer && element.type == "Drawer") return
    when (element.type) {
        "Stack" -> Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(gapDp(element.props.optString("gap", "md"))),
        ) {
            element.children.forEach { child ->
                RenderElement(spec, child, onTap, onEdit, onSlide, skipDrawer)
            }
        }
        "Grid" -> {
            val columns = element.props.optInt("columns", 2).coerceIn(1, 6)
            Column(verticalArrangement = Arrangement.spacedBy(gapDp(element.props.optString("gap", "sm")))) {
                element.children.chunked(columns).forEach { rowIds ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        rowIds.forEach { child ->
                            Box(modifier = Modifier.weight(1f)) {
                                RenderElement(spec, child, onTap, onEdit, onSlide, skipDrawer)
                            }
                        }
                        repeat(columns - rowIds.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }
        "Card" -> Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                val title = element.props.optString("title")
                if (title.isNotEmpty()) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                }
                element.children.forEach { child ->
                    RenderElement(spec, child, onTap, onEdit, onSlide, skipDrawer)
                }
            }
        }
        "Heading" -> Text(
            element.props.optString("text"),
            style = when (element.props.optString("level")) {
                "h2" -> MaterialTheme.typography.headlineSmall
                "h3", "h4" -> MaterialTheme.typography.titleLarge
                else -> MaterialTheme.typography.headlineMedium
            },
        )
        "Text" -> Text(
            element.props.optString("text"),
            style = when (element.props.optString("variant")) {
                "caption" -> MaterialTheme.typography.labelLarge
                "muted" -> MaterialTheme.typography.bodyMedium
                "lead" -> MaterialTheme.typography.titleSmall
                else -> MaterialTheme.typography.bodyLarge
            },
            color = if (element.props.optString("variant") == "caption") {
                MaterialTheme.colorScheme.primary
            } else {
                Color.Unspecified
            },
        )
        "Badge" -> BadgeChip(element.props.optString("text"), element.props.optString("variant"))
        "Progress" -> ProgressBlock(
            label = element.props.optString("label"),
            value = element.props.optLong("value"),
            maximum = element.props.optLong("max"),
        )
        "Button" -> ActionButton(element, onTap)
        "Input" -> FieldBlock(element, onEdit)
        "Slider" -> SliderBlock(element, onSlide)
        "Separator" -> HorizontalDivider()
        "Alert" -> AlertBlock(element)
        "Video" -> VideoBlock(spec, element, onTap, onEdit, onSlide)
        "Drawer" -> RenderDrawer(spec, id, onTap, onEdit, onSlide)
        else -> Text("Unknown component: ${element.type}")
    }
}

@Composable
private fun BadgeChip(text: String, variant: String) {
    val color = when (variant) {
        "default" -> Color(0xFF1B7F4E)
        "destructive" -> Color(0xFFB3261E)
        "outline" -> Color(0xFF9A6B00)
        else -> Color(0xFF5C5C5C)
    }
    Surface(
        color = color.copy(alpha = 0.14f),
        shape = RoundedCornerShape(50),
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            color = color,
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Composable
private fun ProgressBlock(label: String, value: Long, maximum: Long) {
    val fraction = if (maximum <= 0L) 0f else (value.toFloat() / maximum.toFloat()).coerceIn(0f, 1f)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("$label: $value / $maximum", style = MaterialTheme.typography.labelMedium)
        LinearProgressIndicator(progress = { fraction }, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun FieldBlock(element: JsonElement, onEdit: (Long, String) -> Unit) {
    val fieldId = element.changeFieldId ?: return
    OutlinedTextField(
        value = element.props.optString("value"),
        onValueChange = { onEdit(fieldId, it) },
        modifier = Modifier.fillMaxWidth(),
        label = { Text(element.props.optString("label")) },
        singleLine = true,
    )
}

@Composable
private fun SliderBlock(element: JsonElement, onSlide: (Long, Long) -> Unit) {
    val sliderId = element.changeSliderId ?: return
    val min = element.props.optLong("min")
    val max = element.props.optLong("max")
    val value = element.props.optLong("value")
    Column {
        Text(
            "${element.props.optString("label")}: $value",
            style = MaterialTheme.typography.bodyMedium,
        )
        Slider(
            value = value.toFloat(),
            onValueChange = { onSlide(sliderId, it.toLong()) },
            valueRange = min.toFloat()..max.toFloat(),
            steps = ((max - min).toInt() - 1).coerceAtLeast(0),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun VideoBlock(
    spec: JsonSpec,
    element: JsonElement,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val playing = element.props.optBoolean("playing")
    val pulse = rememberInfiniteTransition(label = "video-frames")
    val frame by pulse.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "video-frame",
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(Color(0xFF1C2833), RoundedCornerShape(12.dp)),
        ) {
            Text(
                element.props.optString("poster"),
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp),
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                element.props.optString("overlay"),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                color = Color(0xFFE8F0FE),
                style = MaterialTheme.typography.bodyMedium,
            )
            if (playing) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(frame)
                        .height(6.dp)
                        .background(Color(0xFF7DCEA0)),
                )
            }
        }
        element.children.forEach { child ->
            RenderElement(spec, child, onTap, onEdit, onSlide, skipDrawer = true)
        }
    }
}

@Composable
private fun ActionButton(element: JsonElement, onTap: (Long) -> Unit) {
    val tapId = element.pressTapId ?: return
    val enabled = !element.props.optBoolean("disabled", false)
    val caption = element.props.optString("label")
    val variant = element.props.optString("variant", "primary")
    if (variant == "secondary") {
        OutlinedButton(
            onClick = { onTap(tapId) },
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(caption, maxLines = 1) }
    } else {
        Button(
            onClick = { onTap(tapId) },
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(caption) }
    }
}

@Composable
private fun AlertBlock(element: JsonElement) {
    val kind = element.props.optString("type", "info")
    val color = when (kind) {
        "success" -> Color(0xFF1B7F4E)
        "warning" -> Color(0xFF9A6B00)
        "error" -> Color(0xFFB3261E)
        else -> Color(0xFF1A5276)
    }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = color.copy(alpha = 0.12f),
        shape = RoundedCornerShape(12.dp),
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(element.props.optString("title"), color = color, style = MaterialTheme.typography.titleSmall)
            val message = element.props.optString("message")
            if (message.isNotEmpty()) {
                Text(message, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun RenderDrawer(
    spec: JsonSpec,
    id: String,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    val element = spec.element(id) ?: return
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x99000000)),
        contentAlignment = Alignment.BottomCenter,
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
            tonalElevation = 6.dp,
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(element.props.optString("title"), style = MaterialTheme.typography.titleLarge)
                val description = element.props.optString("description")
                if (description.isNotEmpty()) {
                    Text(description, style = MaterialTheme.typography.bodyMedium)
                }
                element.children.forEach { child ->
                    RenderElement(spec, child, onTap, onEdit, onSlide, skipDrawer = true)
                }
            }
        }
    }
}

private fun gapDp(gap: String) = when (gap) {
    "none" -> 0.dp
    "sm" -> 6.dp
    "lg" -> 16.dp
    "xl" -> 24.dp
    else -> 12.dp
}
