package streamy.spolecne;

import java.util.Map;

/**
 * Pomocná třída pro spouštění ukázek a úloh z jedné lekce <b>jednotlivě</b>.
 *
 * <p>Každá lekce si připraví "katalog" – mapu z klíče (např. {@code "filter"} nebo {@code "1"})
 * na {@link Ukazka}. Podle argumentů programu se spustí právě to, co chceš:</p>
 * <ul>
 *   <li>žádný argument – vypíše se nabídka ukázek (nic se nespustí),</li>
 *   <li>{@code filter} – spustí jen tuto ukázku,</li>
 *   <li>{@code filter map sorted} – spustí vybrané ukázky za sebou,</li>
 *   <li>{@code vse} – spustí všechno v pořadí katalogu.</li>
 * </ul>
 */
public final class Spoustec {

    /** Jedna spustitelná ukázka: popis do nabídky a kód ({@link Runnable}). */
    public record Ukazka(String popis, Runnable kod) {
    }

    private Spoustec() {
    }

    public static void spust(String nazevLekce, Map<String, Ukazka> katalog, String[] args) {
        if (args.length == 0) {
            vypisNabidku(nazevLekce, katalog);
            return;
        }
        for (String klic : args) {
            if (klic.equals("vse")) {
                katalog.forEach(Spoustec::spustJednu);
            } else if (katalog.containsKey(klic)) {
                spustJednu(klic, katalog.get(klic));
            } else {
                System.out.println("Neznámá ukázka: " + klic);
                vypisNabidku(nazevLekce, katalog);
            }
        }
    }

    public static void spustJednu(String klic, Ukazka ukazka) {
        System.out.println("=== " + klic + " – " + ukazka.popis() + " ===");
        ukazka.kod().run();
        System.out.println();
    }

    private static void vypisNabidku(String nazevLekce, Map<String, Ukazka> katalog) {
        System.out.println(nazevLekce);
        System.out.println("Spuštění: zadej jako argument programu klíč ukázky (nebo více klíčů, nebo 'vse').");
        System.out.println("Dostupné ukázky a úlohy:");
        katalog.forEach((klic, ukazka) -> System.out.println("  " + klic + "  –  " + ukazka.popis()));
    }
}
