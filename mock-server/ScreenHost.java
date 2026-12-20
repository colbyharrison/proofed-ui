import dafny.DafnySequence;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import proofed.ledger.dafny.App;

/**
 * Unproved line-protocol host around the Dafny app.
 * The mock HTTP server uses this process to obtain bank screen JSON
 * and to apply tap, edit, and slider events.
 */
public class ScreenHost {
  public static void main(String[] args) throws Exception {
    App app = new App();
    app.__ctor();
    BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
    String line;
    while ((line = in.readLine()) != null) {
      line = line.trim();
      if (line.isEmpty()) {
        continue;
      }
      if (line.equals("SCREEN")) {
        System.out.println(app.GetScreenJson().verbatimString());
      } else if (line.startsWith("TAP ")) {
        app.Tap(new BigInteger(line.substring(4).trim()));
        System.out.println(app.GetScreenJson().verbatimString());
      } else if (line.startsWith("EDIT ")) {
        String rest = line.substring(5);
        int space = rest.indexOf(' ');
        String id = space < 0 ? rest : rest.substring(0, space);
        String text = space < 0 ? "" : rest.substring(space + 1);
        app.Edit(new BigInteger(id), DafnySequence.asUnicodeString(text));
        System.out.println(app.GetScreenJson().verbatimString());
      } else if (line.startsWith("SLIDE ")) {
        String[] parts = line.substring(6).trim().split(" ");
        app.SetSlider(new BigInteger(parts[0]), new BigInteger(parts[1]));
        System.out.println(app.GetScreenJson().verbatimString());
      } else if (line.equals("RESET")) {
        app = new App();
        app.__ctor();
        System.out.println(app.GetScreenJson().verbatimString());
      } else {
        System.out.println("{\"error\":\"unknown command\"}");
      }
      System.out.flush();
    }
  }
}
