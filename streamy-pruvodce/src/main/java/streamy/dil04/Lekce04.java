package streamy.dil04;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Díl 4 – Collectors: collect, toSet, joining, groupingBy, mapping, counting, partitioningBy, toMap.
 * Kapitola: docs/04-collectors.md
 *
 * <p>Pozor: pořadí klíčů v {@code HashMap} není zaručené. Ukázky proto vypisují seřazenou kopii (TreeMap),
 * aby byl výstup stále stejný.</p>
 */
public class Lekce04 {

    static final List<String> ZAZNAMY = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");

    /** Collectors.toList() = starší zápis stejného jako .toList(). Výstup: [Anna, Petr, Karel, Anna] */
    static void ukazkaCollectToList() {
        List<String> jmena = ZAZNAMY.stream()
                .map(z -> z.split(":")[0])
                .collect(Collectors.toList());
        System.out.println(jmena);
    }

    /** toSet() odstraní duplicity (ale bez zaručeného pořadí). Výstup: počet 3 */
    static void ukazkaToSet() {
        Set<String> jmena = ZAZNAMY.stream().map(z -> z.split(":")[0]).collect(Collectors.toSet());
        System.out.println(jmena.size());
    }

    /** joining spojí texty do jednoho. Výstup: Anna, Petr, Karel, Anna */
    static void ukazkaJoining() {
        String spojene = ZAZNAMY.stream()
                .map(z -> z.split(":")[0])
                .collect(Collectors.joining(", "));
        System.out.println(spojene);
    }

    /** groupingBy(klíč) = Map<klíč, List<prvků>>. Výstup: {Anna=[Anna:1234, Anna:4321], Karel=[Karel:1357], Petr=[Petr:6789]} */
    static void ukazkaGroupingBy() {
        Map<String, List<String>> skupiny = ZAZNAMY.stream()
                .collect(Collectors.groupingBy(z -> z.split(":")[0]));
        System.out.println(new java.util.TreeMap<>(skupiny));
    }

    /** groupingBy + mapping: v hodnotách jen to, co chci. Výstup: {Anna=[1234, 4321], Karel=[1357], Petr=[6789]} */
    static void ukazkaGroupingByMapping() {
        Map<String, List<String>> telefony = ZAZNAMY.stream()
                .collect(Collectors.groupingBy(
                        z -> z.split(":")[0],                                        // klíč = jméno
                        Collectors.mapping(z -> z.split(":")[1], Collectors.toList()) // hodnota = číslo
                ));
        System.out.println(new java.util.TreeMap<>(telefony));
    }

    /** groupingBy + counting: kolikrát se který klíč vyskytl. Výstup: {Anna=2, Karel=1, Petr=1} */
    static void ukazkaGroupingByCounting() {
        Map<String, Long> pocty = ZAZNAMY.stream()
                .collect(Collectors.groupingBy(z -> z.split(":")[0], Collectors.counting()));
        System.out.println(new java.util.TreeMap<>(pocty));
    }

    /** partitioningBy rozdělí na dvě skupiny (true/false). Výstup: {false=[3, 5], true=[2, 4]} */
    static void ukazkaPartitioningBy() {
        Map<Boolean, List<Integer>> rozdeleni = List.of(2, 3, 4, 5).stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(rozdeleni);
    }

    /** toMap: klíč a hodnota. Při duplicitním klíči by vznikla výjimka (viz třetí argument). */
    static void ukazkaToMap() {
        Map<String, Integer> delky = List.of("Eva", "Adam", "Tereza").stream()
                .collect(Collectors.toMap(s -> s, String::length));
        System.out.println(new java.util.TreeMap<>(delky));          // {Adam=4, Eva=3, Tereza=6}

        Map<String, String> cisla = ZAZNAMY.stream()
                .collect(Collectors.toMap(
                        z -> z.split(":")[0],
                        z -> z.split(":")[1],
                        (a, b) -> a + "," + b));                      // sloučení při duplicitě klíče
        System.out.println(new java.util.TreeMap<>(cisla));          // {Anna=1234,4321, Karel=1357, Petr=6789}
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("toList", new Ukazka("collect(toList())", Lekce04::ukazkaCollectToList));
        katalog.put("toSet", new Ukazka("toSet", Lekce04::ukazkaToSet));
        katalog.put("joining", new Ukazka("joining", Lekce04::ukazkaJoining));
        katalog.put("groupingBy", new Ukazka("groupingBy", Lekce04::ukazkaGroupingBy));
        katalog.put("mapping", new Ukazka("groupingBy + mapping", Lekce04::ukazkaGroupingByMapping));
        katalog.put("counting", new Ukazka("groupingBy + counting", Lekce04::ukazkaGroupingByCounting));
        katalog.put("partitioningBy", new Ukazka("partitioningBy", Lekce04::ukazkaPartitioningBy));
        katalog.put("toMap", new Ukazka("toMap", Lekce04::ukazkaToMap));
        Spoustec.spust("Díl 4 – Collectors", katalog, args);
    }
}
