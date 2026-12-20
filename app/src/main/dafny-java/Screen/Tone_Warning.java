// Class Tone_Warning
// Dafny class Tone_Warning compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public class Tone_Warning extends Tone {
  public Tone_Warning () {
    super();
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) return true;
    if (other == null) return false;
    if (getClass() != other.getClass()) return false;
    Tone_Warning o = (Tone_Warning)other;
    return true;
  }
  @Override
  public int hashCode() {
    long hash = 5381;
    hash = ((hash << 5) + hash) + 2;
    return (int)hash;
  }

  @Override
  public String toString() {
    StringBuilder s = new StringBuilder();
    s.append("Screen.Tone.Warning");
    return s.toString();
  }
}
