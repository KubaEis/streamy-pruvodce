package streamy.dil06;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Díl 6 – Řazení: sorted, Comparator.comparing, reversed, thenComparing.
 * Kapitola: docs/06-razeni-a-comparator.md
 */
public class Lekce06 {

    /** Jednoduchá třída pro ukázky (záměrně record: konstruktor a gettery vzniknou samy). */
    record Osoba(String jmeno, int vek) {
    }

    static final List<Osoba> LIDE = List.of(
            new Osoba("Eva", 30), new Osoba("Adam", 25), new Osoba("Jan", 30), new Osoba("Marek", 20));

    /** Přirozené řazení čísel a textů. Výstup: [1, 3, 5] a [Adam, Eva, Jan] */
    static void ukazkaPrirozene() {
        System.out.println(List.of(5, 1, 3).stream().sorted().toList());
        System.out.println(List.of("Jan", "Adam", "Eva").stream().sorted().toList());
    }

    /** Sestupně: Comparator.reverseOrder(). Výstup: [5, 3, 1] */
    static void ukazkaSestupne() {
        System.out.println(List.of(5, 1, 3).stream().sorted(Comparator.reverseOrder()).toList());
    }

    /** Podle vlastnosti objektu: Comparator.comparing. Výstup: jména podle věku vzestupně */
    static void ukazkaComparing() {
        System.out.println(LIDE.stream()
                .sorted(Comparator.comparing(Osoba::vek))
                .map(Osoba::jmeno).toList());                     // [Marek, Adam, Eva, Jan]
    }

    /** reversed otočí pořadí. Výstup: [Eva, Jan, Adam, Marek] (shodný věk Eva/Jan zůstane v původním pořadí) */
    static void ukazkaReversed() {
        System.out.println(LIDE.stream()
                .sorted(Comparator.comparing(Osoba::vek).reversed())
                .map(Osoba::jmeno).toList());
    }

    /** thenComparing = druhé kritérium při shodě. Výstup: [Jan, Eva, Adam, Marek] */
    static void ukazkaThenComparing() {
        System.out.println(LIDE.stream()
                .sorted(Comparator.comparing(Osoba::vek).reversed()      // 1. věk sestupně
                        .thenComparing(Osoba::jmeno, Comparator.reverseOrder())) // 2. jméno sestupně
                .map(Osoba::jmeno).toList());
    }

    /** Vlastní lambda: (a, b) -> Integer.compare(b, a) řadí sestupně. Výstup: [30, 30, 25, 20] */
    static void ukazkaLambdaComparator() {
        System.out.println(LIDE.stream()
                .map(Osoba::vek)
                .sorted((a, b) -> Integer.compare(b, a))
                .toList());
    }

    /** Řazení podle posledního písmene (bonus z opáčka). Výstup: [Eva, Tereza, Marek, Adam, Radim, Jan] */
    static void ukazkaPosledniPismeno() {
        List<String> jmena = List.of("Eva", "Adam", "Tereza", "Radim", "Jan", "Marek");
        System.out.println(jmena.stream()
                .sorted(Comparator.comparing(j -> j.charAt(j.length() - 1)))
                .toList());
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("prirozene", new Ukazka("přirozené řazení", Lekce06::ukazkaPrirozene));
        katalog.put("sestupne", new Ukazka("reverseOrder", Lekce06::ukazkaSestupne));
        katalog.put("comparing", new Ukazka("Comparator.comparing", Lekce06::ukazkaComparing));
        katalog.put("reversed", new Ukazka("reversed", Lekce06::ukazkaReversed));
        katalog.put("thenComparing", new Ukazka("thenComparing", Lekce06::ukazkaThenComparing));
        katalog.put("lambda", new Ukazka("vlastní lambda comparator", Lekce06::ukazkaLambdaComparator));
        katalog.put("posledniPismeno", new Ukazka("podle posledního písmene", Lekce06::ukazkaPosledniPismeno));
        Spoustec.spust("Díl 6 – Řazení", katalog, args);
    }
}
