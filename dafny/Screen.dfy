// Screen description types.
// Dafny fills these records. The renderer draws them and sends events back.
// New control kinds live here only when the old description cannot name them.

module Screen {
  datatype Tone = Neutral | Positive | Warning | Danger

  datatype ScreenButton = ScreenButton(caption: string, enabled: bool, tapId: int)

  datatype ScreenField = ScreenField(fieldId: int, caption: string, value: string)

  datatype ScreenSlider = ScreenSlider(
    sliderId: int,
    caption: string,
    value: int,
    min: int,
    max: int
  )

  datatype ScreenProgress = ScreenProgress(caption: string, value: int, maximum: int)

  datatype ScreenBadge = ScreenBadge(text: string, tone: Tone)

  datatype VideoRegion = VideoRegion(
    poster: string,
    overlay: string,
    playing: bool,
    playTapId: int,
    pauseTapId: int
  )

  datatype NavItem = NavItem(caption: string, selected: bool, enabled: bool, tapId: int)

  datatype Card = Card(
    title: string,
    badges: seq<ScreenBadge>,
    lines: seq<string>,
    progress: seq<ScreenProgress>,
    buttons: seq<ScreenButton>
  )

  datatype Section = Section(
    title: string,
    lines: seq<string>,
    cards: seq<Card>,
    fields: seq<ScreenField>,
    sliders: seq<ScreenSlider>,
    buttons: seq<ScreenButton>,
    video: seq<VideoRegion>
  )

  datatype Overlay = Overlay(
    title: string,
    lines: seq<string>,
    fields: seq<ScreenField>,
    sliders: seq<ScreenSlider>,
    buttons: seq<ScreenButton>
  )

  datatype ScreenDesc = ScreenDesc(
    title: string,
    nav: seq<NavItem>,
    crumbs: seq<string>,
    header: seq<string>,
    sections: seq<Section>,
    overlay: seq<Overlay>
  )

  function CardButtons(cards: seq<Card>): seq<ScreenButton>
    decreases |cards|
  {
    if |cards| == 0 then []
    else cards[0].buttons + CardButtons(cards[1..])
  }

  function SectionButtons(section: Section): seq<ScreenButton>
  {
    section.buttons + CardButtons(section.cards) + VideoButtons(section.video)
  }

  function VideoButtons(video: seq<VideoRegion>): seq<ScreenButton>
  {
    if |video| == 0 then []
    else if video[0].playing then
      [ScreenButton("Pause", true, video[0].pauseTapId)]
    else
      [ScreenButton("Play", true, video[0].playTapId)]
  }

  function SectionsButtons(sections: seq<Section>): seq<ScreenButton>
    decreases |sections|
  {
    if |sections| == 0 then []
    else SectionButtons(sections[0]) + SectionsButtons(sections[1..])
  }

  function NavButtons(nav: seq<NavItem>): seq<ScreenButton>
    decreases |nav|
  {
    if |nav| == 0 then []
    else [ScreenButton(nav[0].caption, nav[0].enabled, nav[0].tapId)] + NavButtons(nav[1..])
  }

  function OverlayButtons(overlay: seq<Overlay>): seq<ScreenButton>
  {
    if |overlay| == 0 then [] else overlay[0].buttons
  }

  function AllButtons(desc: ScreenDesc): seq<ScreenButton>
  {
    NavButtons(desc.nav) + SectionsButtons(desc.sections) + OverlayButtons(desc.overlay)
  }

  lemma NavButtonsLength(nav: seq<NavItem>)
    ensures |NavButtons(nav)| == |nav|
    decreases |nav|
  {
    if |nav| != 0 {
      NavButtonsLength(nav[1..]);
    }
  }

  lemma NavButtonsIndex(nav: seq<NavItem>, i: int)
    requires 0 <= i < |nav|
    ensures i < |NavButtons(nav)|
    ensures NavButtons(nav)[i].caption == nav[i].caption
    ensures NavButtons(nav)[i].enabled == nav[i].enabled
    ensures NavButtons(nav)[i].tapId == nav[i].tapId
    decreases i
  {
    NavButtonsLength(nav);
    if i == 0 {
    } else {
      NavButtonsIndex(nav[1..], i - 1);
    }
  }

  lemma AllButtonsNavPrefix(desc: ScreenDesc)
    ensures |AllButtons(desc)| >= |desc.nav|
    ensures forall i :: 0 <= i < |desc.nav| ==>
      AllButtons(desc)[i].tapId == desc.nav[i].tapId &&
      AllButtons(desc)[i].enabled == desc.nav[i].enabled
  {
    NavButtonsLength(desc.nav);
    var i := 0;
    while i < |desc.nav|
      invariant 0 <= i <= |desc.nav|
      invariant forall j :: 0 <= j < i ==>
        AllButtons(desc)[j].tapId == desc.nav[j].tapId &&
        AllButtons(desc)[j].enabled == desc.nav[j].enabled
    {
      NavButtonsIndex(desc.nav, i);
      i := i + 1;
    }
  }

  lemma SectionButtonsPrefix(section: Section)
    ensures |SectionButtons(section)| >= |section.buttons|
    ensures forall i :: 0 <= i < |section.buttons| ==>
      SectionButtons(section)[i] == section.buttons[i]
  {
  }

  lemma SectionsButtonsPrefix(sections: seq<Section>)
    requires |sections| >= 1
    ensures |SectionsButtons(sections)| >= |SectionButtons(sections[0])|
    ensures forall i :: 0 <= i < |SectionButtons(sections[0])| ==>
      SectionsButtons(sections)[i] == SectionButtons(sections[0])[i]
  {
  }
}
