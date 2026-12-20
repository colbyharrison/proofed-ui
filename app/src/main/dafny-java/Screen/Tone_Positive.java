// Class Tone_Positive
// Dafny class Tone_Positive compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Tone_Positive extends Tone {
  public Tone_Positive () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Tone_Positive o = (Tone_Positive)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 1;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Tone.Positive");
    return s.toString();
  }
}
