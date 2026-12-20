// Class VideoRegion
// Dafny class VideoRegion compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class VideoRegion {
  public dafny.DafnySequence<? extends dafny.CodePoint> _poster;
  public dafny.DafnySequence<? extends dafny.CodePoint> _overlay;
  public boolean _playing;
  public java.math.BigInteger _playTapId;
  public java.math.BigInteger _pauseTapId;
  public VideoRegion (dafny.DafnySequence<? extends dafny.CodePoint> poster, dafny.DafnySequence<? extends dafny.CodePoint> overlay, boolean playing, java.math.BigInteger playTapId, java.math.BigInteger pauseTapId) {
    this._poster = poster;
    this._overlay = overlay;
    this._playing = playing;
    this._playTapId = playTapId;
    this._pauseTapId = pauseTapId;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    VideoRegion o = (VideoRegion)other;
    return true && java.util.Objects.equals(this._poster, o._poster) && java.util.Objects.equals(this._overlay, o._overlay) && this._playing == o._playing && java.util.Objects.equals(this._playTapId, o._playTapId) && java.util.Objects.equals(this._pauseTapId, o._pauseTapId);
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._poster);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._overlay);
    hash = ((hash << 5) + hash) + Boolean.hashCode(this._playing);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._playTapId);
    hash = ((hash << 5) + hash) + java.util.Objects.hashCode(this._pauseTapId);
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.VideoRegion.VideoRegion");
    s.append("(");
    s.append(dafny.Helpers.ToStringLiteral(this._poster));
    s.append(", ");
    s.append(dafny.Helpers.ToStringLiteral(this._overlay));
    s.append(", ");
    s.append(this._playing);
    s.append(", ");
    s.append(dafny.Helpers.toString(this._playTapId));
    s.append(", ");
    s.append(dafny.Helpers.toString(this._pauseTapId));
    s.append(")");
    return s.toString();
  }
  private static final dafny.TypeDescriptor<VideoRegion> _TYPE = dafny.TypeDescriptor.<VideoRegion>referenceWithInitializer(VideoRegion.class, () -> VideoRegion.Default());
  public static dafny.TypeDescriptor<VideoRegion> _typeDescriptor() {
    return (dafny.TypeDescriptor<VideoRegion>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final VideoRegion theDefault = VideoRegion.create(dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), dafny.DafnySequence.<dafny.CodePoint> empty(dafny.TypeDescriptor.UNICODE_CHAR), false, java.math.BigInteger.ZERO, java.math.BigInteger.ZERO);
  public static VideoRegion Default() {
    return theDefault;
  }
  public static VideoRegion create(dafny.DafnySequence<? extends dafny.CodePoint> poster, dafny.DafnySequence<? extends dafny.CodePoint> overlay, boolean playing, java.math.BigInteger playTapId, java.math.BigInteger pauseTapId) {
    return new VideoRegion(poster, overlay, playing, playTapId, pauseTapId);
  }
  public static VideoRegion create_VideoRegion(dafny.DafnySequence<? extends dafny.CodePoint> poster, dafny.DafnySequence<? extends dafny.CodePoint> overlay, boolean playing, java.math.BigInteger playTapId, java.math.BigInteger pauseTapId) {
    return create(poster, overlay, playing, playTapId, pauseTapId);
  }
  public boolean is_VideoRegion() { return true; }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_poster() {
    return this._poster;
  }
  public dafny.DafnySequence<? extends dafny.CodePoint> dtor_overlay() {
    return this._overlay;
  }
  public boolean dtor_playing() {
    return this._playing;
  }
  public java.math.BigInteger dtor_playTapId() {
    return this._playTapId;
  }
  public java.math.BigInteger dtor_pauseTapId() {
    return this._pauseTapId;
  }
}
