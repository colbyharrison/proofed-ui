// Class Tone_Danger
// Dafny class Tone_Danger compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Tone_Danger extends Tone {
  public Tone_Danger () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Tone_Danger o = (Tone_Danger)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 3;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Tone.Danger");
    return s.toString();
  }
}
