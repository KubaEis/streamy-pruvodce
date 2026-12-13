package streamy.dil01;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Díl 1 – Základy streamů: zdroj, pipeline, terminální operace, líné vyhodnocení.
 * Kapitola: docs/01-zaklady-streamu.md
 */
public class Lekce01 {

    /** Cyklus vs. stream: stejný úkol (součet sudých čísel). Výstup: 12 a 12 */
    static void ukazkaCyklusVsStream() {
        List<Integer> cisla = List.of(1, 2, 3, 4, 5, 6);

        int soucet = 0;                       // imperativně: JAK to spočítat
        for (int c : cisla) {
            if (c % 2 == 0) soucet += c;
        }
        System.out.println(soucet);

        int soucet2 = cisla.stream()          // deklarativně: CO chci
                .filter(c -> c % 2 == 0)
                .mapToInt(c -> c)
                .sum();
        System.out.println(soucet2);
    }

    /** Čtyři nejčastější zdroje streamu. Výstup: 3, 3, 3, 5 */
    static void ukazkaZdroje() {
        List<String> seznam = List.of("a", "b", "c");
        String[] pole = {"a", "b", "c"};

        System.out.println(seznam.stream().count());                  // z kolekce
        System.out.println(Arrays.stream(pole).count());              // z pole
        System.out.println(Stream.of("a", "b", "c").count());         // z výčtu hodnot
        System.out.println(IntStream.rangeClosed(1, 5).count());      // z rozsahu čísel 1..5
    }

    /** Pipeline: zdroj -> mezilehlé operace -> terminální operace. Výstup: [16, 36] */
    static void ukazkaPipeline() {
        List<Integer> vysledek = List.of(1, 2, 3, 4, 5, 6).stream()   // ZDROJ
                .filter(n -> n % 2 == 0)                              // mezilehlá: 2, 4, 6
                .map(n -> n * n)                                      // mezilehlá: 4, 16, 36
                .filter(n -> n > 10)                                  // mezilehlá: 16, 36
                .toList();                                            // TERMINÁLNÍ: spustí výpočet
        System.out.println(vysledek);
    }

    /** Líné vyhodnocení: bez terminální operace se nic nevypíše. */
    static void ukazkaLinost() {
        Stream<Integer> stream = Stream.of(1, 2, 3)
                .peek(n -> System.out.println("zpracovávám " + n));   // jen popis, nic se neděje
        System.out.println("pipeline sestavena, zatím nic neběželo");
        stream.toList();                                              // terminální -> teprve teď se vypisuje
    }

    /** Stream lze použít jen jednou. Výstup: 3, pak chybová hláška. */
    static void ukazkaJedenStream() {
        Stream<String> stream = Stream.of("a", "b", "c");
        System.out.println(stream.count());
        try {
            stream.count();                                           // druhé použití
        } catch (IllegalStateException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
    }

    /** Stream nemění zdroj. Výstup: [1, 2, 3, 4] a [2, 4] */
    static void ukazkaNemeniZdroj() {
        List<Integer> zdroj = List.of(1, 2, 3, 4);
        List<Integer> sude = zdroj.stream().filter(n -> n % 2 == 0).toList();
        System.out.println(zdroj);
        System.out.println(sude);
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("cyklus", new Ukazka("cyklus vs. stream", Lekce01::ukazkaCyklusVsStream));
        katalog.put("zdroje", new Ukazka("zdroje streamu", Lekce01::ukazkaZdroje));
        katalog.put("pipeline", new Ukazka("zdroj -> mezilehlé -> terminální", Lekce01::ukazkaPipeline));
        katalog.put("linost", new Ukazka("líné vyhodnocení", Lekce01::ukazkaLinost));
        katalog.put("jedenStream", new Ukazka("stream lze použít jen jednou", Lekce01::ukazkaJedenStream));
        katalog.put("nemeniZdroj", new Ukazka("stream nemění zdroj", Lekce01::ukazkaNemeniZdroj));
        Spoustec.spust("Díl 1 – Základy streamů", katalog, args);
    }
}
