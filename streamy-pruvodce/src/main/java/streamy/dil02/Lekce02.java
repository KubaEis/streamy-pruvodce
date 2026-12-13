package streamy.dil02;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Díl 2 – Mezilehlé operace: filter, map, distinct, sorted, limit, skip, flatMap, mapToInt.
 * Kapitola: docs/02-mezilehle-operace.md
 */
public class Lekce02 {

    static final List<Integer> CISLA = List.of(5, 3, 8, 3, 1, 8, 10);

    /** filter ponechá prvky, pro které je podmínka true. Výstup: [8, 8, 10] */
    static void ukazkaFilter() {
        System.out.println(CISLA.stream().filter(n -> n > 5).toList());
    }

    /** map změní každý prvek (počet prvků zůstane). Výstup: [10, 6, 16, 6, 2, 16, 20] */
    static void ukazkaMap() {
        System.out.println(CISLA.stream().map(n -> n * 2).toList());
    }

    /** map může změnit i typ prvků. Výstup: [3, 4, 6] */
    static void ukazkaMapZmenaTypu() {
        List<String> slova = List.of("Eva", "Adam", "Tereza");
        List<Integer> delky = slova.stream().map(String::length).toList();
        System.out.println(delky);
    }

    /** distinct odstraní duplicity. Výstup: [5, 3, 8, 1, 10] */
    static void ukazkaDistinct() {
        System.out.println(CISLA.stream().distinct().toList());
    }

    /** sorted bez argumentu = přirozené řazení. Výstup: [1, 3, 3, 5, 8, 8, 10] */
    static void ukazkaSorted() {
        System.out.println(CISLA.stream().sorted().toList());
    }

    /** limit vezme prvních n, skip n prvních přeskočí. Výstup: [5, 3, 8] a [3, 1, 8, 10] */
    static void ukazkaLimitSkip() {
        System.out.println(CISLA.stream().limit(3).toList());
        System.out.println(CISLA.stream().skip(3).toList());
    }

    /** Řetězení: pořadí operací je důležité. Výstup: [64, 100] */
    static void ukazkaRetezeni() {
        List<Integer> vysledek = CISLA.stream()
                .filter(n -> n > 5)       // 8, 8, 10
                .distinct()               // 8, 10
                .map(n -> n * n)          // 64, 100
                .toList();
        System.out.println(vysledek);
    }

    /** split + Arrays.stream: zpracování textu. Výstup: [Stream, API, v, jazyce, Java] */
    static void ukazkaTextNaSlova() {
        String text = "Stream API v jazyce Java";
        String[] slova = text.split(" ");                  // pole slov
        System.out.println(Arrays.stream(slova).toList()); // pole -> stream -> seznam
    }

    /** flatMap "zploští" streamy do jednoho. Výstup: [a, b, c, d] */
    static void ukazkaFlatMap() {
        List<List<String>> seznamSeznamu = List.of(List.of("a", "b"), List.of("c", "d"));
        System.out.println(seznamSeznamu.stream().flatMap(List::stream).toList());
    }

    /** mapToInt vytvoří IntStream (má sum, average, max...). Výstup: 38 */
    static void ukazkaMapToInt() {
        int soucet = CISLA.stream().mapToInt(Integer::intValue).sum();
        System.out.println(soucet);
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("filter", new Ukazka("filter", Lekce02::ukazkaFilter));
        katalog.put("map", new Ukazka("map", Lekce02::ukazkaMap));
        katalog.put("mapTyp", new Ukazka("map se změnou typu", Lekce02::ukazkaMapZmenaTypu));
        katalog.put("distinct", new Ukazka("distinct", Lekce02::ukazkaDistinct));
        katalog.put("sorted", new Ukazka("sorted", Lekce02::ukazkaSorted));
        katalog.put("limitSkip", new Ukazka("limit a skip", Lekce02::ukazkaLimitSkip));
        katalog.put("retezeni", new Ukazka("řetězení operací", Lekce02::ukazkaRetezeni));
        katalog.put("text", new Ukazka("text na slova", Lekce02::ukazkaTextNaSlova));
        katalog.put("flatMap", new Ukazka("flatMap", Lekce02::ukazkaFlatMap));
        katalog.put("mapToInt", new Ukazka("mapToInt", Lekce02::ukazkaMapToInt));
        Spoustec.spust("Díl 2 – Mezilehlé operace", katalog, args);
    }
}
