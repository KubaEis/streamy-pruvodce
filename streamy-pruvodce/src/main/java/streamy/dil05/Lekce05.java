package streamy.dil05;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Díl 5 – Optional: obálka na hodnotu, která může chybět.
 * Kapitola: docs/05-optional.md
 */
public class Lekce05 {

    static final List<Integer> CISLA = List.of(7, 2, 9, 4, 10, 3);

    /** Vytvoření Optionalu. Výstup: Optional[5], Optional.empty, Optional.empty */
    static void ukazkaVytvoreni() {
        System.out.println(Optional.of(5));              // hodnota musí být != null
        System.out.println(Optional.empty());            // prázdný
        System.out.println(Optional.ofNullable(null));   // null -> prázdný
    }

    /** Stream vrací Optional z findFirst/findAny/min/max/reduce. Výstup: Optional[10] */
    static void ukazkaZeStreamu() {
        Optional<Integer> cislo = CISLA.stream().filter(x -> x % 2 == 0 && x > 5).findFirst();
        System.out.println(cislo);
    }

    /** isPresent / isEmpty. Výstup: true, false */
    static void ukazkaIsPresent() {
        Optional<Integer> cislo = CISLA.stream().filter(x -> x > 5).findFirst();
        System.out.println(cislo.isPresent());
        System.out.println(cislo.isEmpty());
    }

    /** orElse = náhradní hodnota. Výstup: 10 a -1 */
    static void ukazkaOrElse() {
        System.out.println(CISLA.stream().filter(x -> x > 9).findFirst().orElse(-1));
        System.out.println(CISLA.stream().filter(x -> x > 99).findFirst().orElse(-1));
    }

    /** ifPresent: akce jen když hodnota existuje. Výstup: dvojnásobek: 20 (a u prázdného nic) */
    static void ukazkaIfPresent() {
        CISLA.stream().filter(x -> x > 9).findFirst().ifPresent(x -> System.out.println("dvojnásobek: " + x * 2));
        CISLA.stream().filter(x -> x > 99).findFirst().ifPresent(x -> System.out.println("tohle se nevypíše"));
    }

    /** ifPresentOrElse: akce pro obě možnosti. Výstup: 20 a nenalezeno */
    static void ukazkaIfPresentOrElse() {
        for (int limit : new int[]{9, 99}) {
            CISLA.stream().filter(x -> x > limit).findFirst().ifPresentOrElse(
                    x -> System.out.println(x * 2),
                    () -> System.out.println("nenalezeno"));
        }
    }

    /** map a filter na Optionalu. Výstup: Optional[20] a Optional.empty */
    static void ukazkaMapFilter() {
        Optional<Integer> cislo = Optional.of(10);
        System.out.println(cislo.map(x -> x * 2));
        System.out.println(cislo.filter(x -> x > 50));
    }

    /** orElseThrow: když hodnota chybí, vyhoď výjimku. Výstup: Chyba: NoSuchElementException */
    static void ukazkaOrElseThrow() {
        try {
            CISLA.stream().filter(x -> x > 99).findFirst().orElseThrow();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Chyba: " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("vytvoreni", new Ukazka("of, empty, ofNullable", Lekce05::ukazkaVytvoreni));
        katalog.put("zeStreamu", new Ukazka("Optional ze streamu", Lekce05::ukazkaZeStreamu));
        katalog.put("isPresent", new Ukazka("isPresent a isEmpty", Lekce05::ukazkaIsPresent));
        katalog.put("orElse", new Ukazka("orElse", Lekce05::ukazkaOrElse));
        katalog.put("ifPresent", new Ukazka("ifPresent", Lekce05::ukazkaIfPresent));
        katalog.put("ifPresentOrElse", new Ukazka("ifPresentOrElse", Lekce05::ukazkaIfPresentOrElse));
        katalog.put("mapFilter", new Ukazka("map a filter", Lekce05::ukazkaMapFilter));
        katalog.put("orElseThrow", new Ukazka("orElseThrow", Lekce05::ukazkaOrElseThrow));
        Spoustec.spust("Díl 5 – Optional", katalog, args);
    }
}
