package proofed.ledger

import Screen.Card
import Screen.NavItem
import Screen.Overlay
import Screen.ScreenBadge
import Screen.ScreenButton
import Screen.ScreenDesc
import Screen.ScreenField
import Screen.ScreenProgress
import Screen.ScreenSlider
import Screen.Section
import Screen.Tone
import Screen.VideoRegion
import dafny.CodePoint
import dafny.DafnySequence
import proofed.ledger.dafny.App
import java.math.BigInteger

/**
 * Boundary around the verified Dafny app.
 *
 * This class converts the screen description and forwards tap ids, field
 * text, and slider values. It does not format money, choose a page, hide
 * controls, or decide whether an action is allowed.
 */
class BankClient {
    private val app: App = App().also { it.__ctor() }

    fun screen(): ScreenUi = toScreen(app.GetScreen())

    fun tap(tapId: Long): ScreenUi {
        app.Tap(BigInteger.valueOf(tapId))
        return screen()
    }

    fun edit(fieldId: Long, text: String): ScreenUi {
        app.Edit(BigInteger.valueOf(fieldId), DafnySequence.asUnicodeString(text))
        return screen()
    }

    fun slide(sliderId: Long, value: Long): ScreenUi {
        app.SetSlider(BigInteger.valueOf(sliderId), BigInteger.valueOf(value))
        return screen()
    }

    private fun toScreen(desc: ScreenDesc): ScreenUi = ScreenUi(
        title = string(desc._title),
        nav = items(desc._nav).map(::toNav),
        crumbs = strings(desc._crumbs),
        header = strings(desc._header),
        sections = items(desc._sections).map(::toSection),
        overlay = items(desc._overlay).map(::toOverlay),
    )

    private fun toNav(item: NavItem) = NavUi(
        caption = string(item._caption),
        selected = item._selected,
        enabled = item._enabled,
        tapId = item._tapId.toLong(),
    )

    private fun toSection(section: Section) = SectionUi(
        title = string(section._title),
        lines = strings(section._lines),
        cards = items(section._cards).map(::toCard),
        fields = items(section._fields).map(::toField),
        sliders = items(section._sliders).map(::toSlider),
        buttons = items(section._buttons).map(::toButton),
        video = items(section._video).map(::toVideo),
    )

    private fun toCard(card: Card) = CardUi(
        title = string(card._title),
        badges = items(card._badges).map(::toBadge),
        lines = strings(card._lines),
        progress = items(card._progress).map(::toProgress),
        buttons = items(card._buttons).map(::toButton),
    )

    private fun toOverlay(overlay: Overlay) = OverlayUi(
        title = string(overlay._title),
        lines = strings(overlay._lines),
        fields = items(overlay._fields).map(::toField),
        sliders = items(overlay._sliders).map(::toSlider),
        buttons = items(overlay._buttons).map(::toButton),
    )

    private fun toField(field: ScreenField) = FieldUi(
        fieldId = field._fieldId.toLong(),
        caption = string(field._caption),
        value = string(field._value),
    )

    private fun toButton(button: ScreenButton) = ButtonUi(
        caption = string(button._caption),
        enabled = button._enabled,
        tapId = button._tapId.toLong(),
    )

    private fun toSlider(slider: ScreenSlider) = SliderUi(
        sliderId = slider._sliderId.toLong(),
        caption = string(slider._caption),
        value = slider._value.toLong(),
        min = slider._min.toLong(),
        max = slider._max.toLong(),
    )

    private fun toProgress(progress: ScreenProgress) = ProgressUi(
        caption = string(progress._caption),
        value = progress._value.toLong(),
        maximum = progress._maximum.toLong(),
    )

    private fun toBadge(badge: ScreenBadge) = BadgeUi(
        text = string(badge._text),
        tone = toneName(badge._tone),
    )

    private fun toVideo(video: VideoRegion) = VideoUi(
        poster = string(video._poster),
        overlay = string(video._overlay),
        playing = video._playing,
        playTapId = video._playTapId.toLong(),
        pauseTapId = video._pauseTapId.toLong(),
    )

    private fun toneName(tone: Tone): String = when {
        tone.is_Positive -> "positive"
        tone.is_Warning -> "warning"
        tone.is_Danger -> "danger"
        else -> "neutral"
    }

    private fun string(value: DafnySequence<out CodePoint>): String = value.verbatimString()

    private fun strings(sequence: DafnySequence<out DafnySequence<out CodePoint>>): List<String> =
        items(sequence).map(::string)

    private fun <T> items(sequence: DafnySequence<out T>): List<T> =
        (0 until sequence.length()).map { sequence.select(it) }
}

data class ScreenUi(
    val title: String,
    val nav: List<NavUi>,
    val crumbs: List<String>,
    val header: List<String>,
    val sections: List<SectionUi>,
    val overlay: List<OverlayUi>,
) {
    fun allLines(): List<String> =
        header + sections.flatMap { section ->
            section.lines + section.cards.flatMap { it.lines } +
                section.progressLines() + section.video.flatMap { listOf(it.poster, it.overlay) }
        } + overlay.flatMap { it.lines }

    fun allButtons(): List<ButtonUi> =
        nav.map { ButtonUi(it.caption, it.enabled, it.tapId) } +
            sections.flatMap { section ->
                section.buttons + section.cards.flatMap { it.buttons } +
                    section.video.flatMap { video ->
                        if (video.playing) {
                            listOf(ButtonUi("Pause", true, video.pauseTapId))
                        } else {
                            listOf(ButtonUi("Play", true, video.playTapId))
                        }
                    }
            } + overlay.flatMap { it.buttons }

    fun allCards(): List<CardUi> = sections.flatMap { it.cards }

    fun allSliders(): List<SliderUi> =
        sections.flatMap { it.sliders } + overlay.flatMap { it.sliders }
}

private fun SectionUi.progressLines(): List<String> =
    cards.flatMap { card -> card.progress.map { it.caption } }

data class NavUi(
    val caption: String,
    val selected: Boolean,
    val enabled: Boolean,
    val tapId: Long,
)

data class SectionUi(
    val title: String,
    val lines: List<String>,
    val cards: List<CardUi>,
    val fields: List<FieldUi>,
    val sliders: List<SliderUi>,
    val buttons: List<ButtonUi>,
    val video: List<VideoUi>,
)

data class CardUi(
    val title: String,
    val badges: List<BadgeUi>,
    val lines: List<String>,
    val progress: List<ProgressUi>,
    val buttons: List<ButtonUi>,
)

data class OverlayUi(
    val title: String,
    val lines: List<String>,
    val fields: List<FieldUi>,
    val sliders: List<SliderUi>,
    val buttons: List<ButtonUi>,
)

data class FieldUi(
    val fieldId: Long,
    val caption: String,
    val value: String,
)

data class ButtonUi(
    val caption: String,
    val enabled: Boolean,
    val tapId: Long,
)

data class SliderUi(
    val sliderId: Long,
    val caption: String,
    val value: Long,
    val min: Long,
    val max: Long,
)

data class ProgressUi(
    val caption: String,
    val value: Long,
    val maximum: Long,
)

data class BadgeUi(
    val text: String,
    val tone: String,
)

data class VideoUi(
    val poster: String,
    val overlay: String,
    val playing: Boolean,
    val playTapId: Long,
    val pauseTapId: Long,
)
