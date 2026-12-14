package streamy;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

// Zachytí výpis na System.out, aby šel porovnat s očekávaným výstupem.
public final class TestPomucky {

    private TestPomucky() {
    }

    // Spustí kód a vrátí řádky, které vypsal (konce řádků sjednocené na \n).
    public static List<String> radky(Runnable kod) {
        PrintStream puvodni = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream nahradni = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(nahradni);
            kod.run();
        } finally {
            System.setOut(puvodni);
        }
        String text = buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        if (text.isEmpty()) {
            return List.of();
        }
        return List.of(text.split("\n", -1)).subList(0, text.split("\n", -1).length - 1);
    }
}
