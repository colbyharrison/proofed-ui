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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
 * Dumb renderer. It walks the Dafny screen description and draws it.
 * Taps, field edits, and slider values go back to the core.
 *
 * When a video region is marked playing, this file animates a local bar.
 * Those frames are not in the description and are not proved.
 */
@Composable
fun BankAppScreen(
    screen: ScreenUi,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(screen.title, style = MaterialTheme.typography.headlineMedium)
                NavRow(screen.nav, onTap)
                if (screen.crumbs.isNotEmpty()) {
                    Text(
                        screen.crumbs.joinToString("  /  "),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                screen.header.forEach { line ->
                    Text(line, style = MaterialTheme.typography.bodyLarge)
                }
                screen.sections.forEach { section ->
                    SectionBlock(section, onTap, onEdit, onSlide)
                }
                Spacer(Modifier.height(24.dp))
            }
        }
        screen.overlay.firstOrNull()?.let { overlay ->
            OverlaySheet(overlay, onTap, onEdit, onSlide)
        }
    }
}

@Composable
private fun NavRow(nav: List<NavUi>, onTap: (Long) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        nav.chunked(2).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rowItems.forEach { item ->
                    if (item.selected) {
                        Button(
                            onClick = { onTap(item.tapId) },
                            enabled = item.enabled,
                            modifier = Modifier.weight(1f),
                        ) { Text(item.caption, maxLines = 1) }
                    } else {
                        OutlinedButton(
                            onClick = { onTap(item.tapId) },
                            enabled = item.enabled,
                            modifier = Modifier.weight(1f),
                        ) { Text(item.caption, maxLines = 1) }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionBlock(
    section: SectionUi,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (section.title.isNotEmpty()) {
            Text(section.title, style = MaterialTheme.typography.titleMedium)
        }
        section.lines.forEach { line ->
            Text(line, style = MaterialTheme.typography.bodyMedium)
        }
        section.cards.forEach { card ->
            CardBlock(card, onTap)
        }
        section.fields.forEach { field ->
            FieldBlock(field, onEdit)
        }
        section.sliders.forEach { slider ->
            SliderBlock(slider, onSlide)
        }
        section.video.forEach { video ->
            VideoBlock(video, onTap)
        }
        section.buttons.forEach { button ->
            ActionButton(button, onTap)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CardBlock(card: CardUi, onTap: (Long) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(card.title, style = MaterialTheme.typography.titleSmall)
            if (card.badges.isNotEmpty()) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    card.badges.forEach { badge -> BadgeChip(badge) }
                }
            }
            card.lines.forEach { line ->
                Text(line, style = MaterialTheme.typography.bodyMedium)
            }
            card.progress.forEach { progress -> ProgressBlock(progress) }
            card.buttons.forEach { button -> ActionButton(button, onTap) }
        }
    }
}

@Composable
private fun BadgeChip(badge: BadgeUi) {
    val color = when (badge.tone) {
        "positive" -> Color(0xFF1B7F4E)
        "warning" -> Color(0xFF9A6B00)
        "danger" -> Color(0xFFB3261E)
        else -> Color(0xFF5C5C5C)
    }
    Surface(
        color = color.copy(alpha = 0.14f),
        shape = RoundedCornerShape(50),
    ) {
        Text(
            badge.text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            color = color,
            style = MaterialTheme.typography.labelMedium,
        )
    }
}

@Composable
private fun ProgressBlock(progress: ProgressUi) {
    val fraction = if (progress.maximum <= 0L) {
        0f
    } else {
        (progress.value.toFloat() / progress.maximum.toFloat()).coerceIn(0f, 1f)
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "${progress.caption}: ${progress.value} / ${progress.maximum}",
            style = MaterialTheme.typography.labelMedium,
        )
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun FieldBlock(field: FieldUi, onEdit: (Long, String) -> Unit) {
    OutlinedTextField(
        value = field.value,
        onValueChange = { onEdit(field.fieldId, it) },
        modifier = Modifier.fillMaxWidth(),
        label = { Text(field.caption) },
        singleLine = true,
    )
}

@Composable
private fun SliderBlock(slider: SliderUi, onSlide: (Long, Long) -> Unit) {
    Column {
        Text(
            "${slider.caption}: ${slider.value}",
            style = MaterialTheme.typography.bodyMedium,
        )
        Slider(
            value = slider.value.toFloat(),
            onValueChange = { onSlide(slider.sliderId, it.toLong()) },
            valueRange = slider.min.toFloat()..slider.max.toFloat(),
            steps = ((slider.max - slider.min).toInt() - 1).coerceAtLeast(0),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun VideoBlock(video: VideoUi, onTap: (Long) -> Unit) {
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
                video.poster,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp),
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                video.overlay,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                color = Color(0xFFE8F0FE),
                style = MaterialTheme.typography.bodyMedium,
            )
            if (video.playing) {
                // Local frames only. The core described playing=true, not these pixels.
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(frame)
                        .height(6.dp)
                        .background(Color(0xFF7DCEA0)),
                )
            }
        }
        if (video.playing) {
            ActionButton(ButtonUi("Pause", true, video.pauseTapId), onTap)
        } else {
            ActionButton(ButtonUi("Play", true, video.playTapId), onTap)
        }
    }
}

@Composable
private fun ActionButton(button: ButtonUi, onTap: (Long) -> Unit) {
    Button(
        onClick = { onTap(button.tapId) },
        enabled = button.enabled,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(button.caption)
    }
}

@Composable
private fun OverlaySheet(
    overlay: OverlayUi,
    onTap: (Long) -> Unit,
    onEdit: (Long, String) -> Unit,
    onSlide: (Long, Long) -> Unit,
) {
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
                Text(overlay.title, style = MaterialTheme.typography.titleLarge)
                overlay.lines.forEach { line ->
                    Text(line, style = MaterialTheme.typography.bodyMedium)
                }
                overlay.fields.forEach { field -> FieldBlock(field, onEdit) }
                overlay.sliders.forEach { slider -> SliderBlock(slider, onSlide) }
                overlay.buttons.forEach { button -> ActionButton(button, onTap) }
            }
        }
    }
}
