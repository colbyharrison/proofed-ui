// Class Tone
// Dafny class Tone compiled into Java
package Screen;

@SuppressWarnings({"unchecked", "deprecation"})
public abstract class Tone {
  public Tone() {
  }
  private static final dafny.TypeDescriptor<Tone> _TYPE = dafny.TypeDescriptor.<Tone>referenceWithInitializer(Tone.class, () -> Tone.Default());
  public static dafny.TypeDescriptor<Tone> _typeDescriptor() {
    return (dafny.TypeDescriptor<Tone>) (dafny.TypeDescriptor<?>) _TYPE;
  }

  private static final Tone theDefault = Tone.create_Neutral();
  public static Tone Default() {
    return theDefault;
  }
  public static Tone create_Neutral() {
    return new Tone_Neutral();
  }
  public static Tone create_Positive() {
    return new Tone_Positive();
  }
  public static Tone create_Warning() {
    return new Tone_Warning();
  }
  public static Tone create_Danger() {
    return new Tone_Danger();
  }
  public boolean is_Neutral() { return this instanceof Tone_Neutral; }
  public boolean is_Positive() { return this instanceof Tone_Positive; }
  public boolean is_Warning() { return this instanceof Tone_Warning; }
  public boolean is_Danger() { return this instanceof Tone_Danger; }
  public static java.util.ArrayList<Tone> AllSingletonConstructors() {
    java.util.ArrayList<Tone> singleton_iterator = new java.util.ArrayList<>();
    singleton_iterator.add(new Tone_Neutral());
    singleton_iterator.add(new Tone_Positive());
    singleton_iterator.add(new Tone_Warning());
    singleton_iterator.add(new Tone_Danger());
    return singleton_iterator;
  }
}
