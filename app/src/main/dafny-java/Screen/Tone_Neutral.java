// Class Tone_Neutral
// Dafny class Tone_Neutral compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Tone_Neutral extends Tone {
  public Tone_Neutral () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Tone_Neutral o = (Tone_Neutral)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 0;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Tone.Neutral");
    return s.toString();
  }
}
