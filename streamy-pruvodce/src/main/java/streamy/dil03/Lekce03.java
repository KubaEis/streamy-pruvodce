package streamy.dil03;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;

/**
 * Díl 3 – Terminální operace: forEach, count, sum, average, min/max, reduce, match, find, toList.
 * Kapitola: docs/03-terminalni-operace.md
 */
public class Lekce03 {

    static final List<Integer> CISLA = List.of(45, 78, 92, 60, 30);

    /** forEach provede akci pro každý prvek. Výstup: 45 78 92 60 30 (každé na řádku) */
    static void ukazkaForEach() {
        CISLA.stream().forEach(System.out::println);
    }

    /** count vrací long. Výstup: 5 */
    static void ukazkaCount() {
        System.out.println(CISLA.stream().count());
    }

    /** sum/average/min/max existují na IntStreamu (proto mapToInt). Výstup: 305, 61.0 */
    static void ukazkaSumAverage() {
        int soucet = CISLA.stream().mapToInt(x -> x).sum();
        double prumer = CISLA.stream().mapToInt(x -> x).average().orElse(0);  // average vrací OptionalDouble
        System.out.println(soucet);
        System.out.println(prumer);
    }

    /** Prázdný stream: average nemá co spočítat -> OptionalDouble.empty. Výstup: 0.0 a OptionalDouble.empty */
    static void ukazkaPrazdnyPrumer() {
        OptionalDouble prumer = List.<Integer>of().stream().mapToInt(x -> x).average();
        System.out.println(prumer.orElse(0));
        System.out.println(prumer);
    }

    /** min/max pomocí IntStreamu a přes Comparator. Výstup: 30, 92 */
    static void ukazkaMinMax() {
        System.out.println(CISLA.stream().mapToInt(x -> x).min().getAsInt());
        System.out.println(CISLA.stream().max(Integer::compare).get());
    }

    /** reduce skládá prvky do jedné hodnoty. Výstup: 305 */
    static void ukazkaReduce() {
        int soucet = CISLA.stream().reduce(0, Integer::sum);   // 0 = počáteční hodnota
        System.out.println(soucet);
    }

    /** anyMatch / allMatch / noneMatch vrací boolean. Výstup: true, false, true */
    static void ukazkaMatch() {
        System.out.println(CISLA.stream().anyMatch(x -> x > 90));    // aspoň jeden
        System.out.println(CISLA.stream().allMatch(x -> x > 50));    // všechny
        System.out.println(CISLA.stream().noneMatch(x -> x > 100));  // žádný
    }

    /** findFirst vrací Optional (prvek nemusí existovat). Výstup: Optional[92] a Optional.empty */
    static void ukazkaFindFirst() {
        System.out.println(CISLA.stream().filter(x -> x > 90).findFirst());
        System.out.println(CISLA.stream().filter(x -> x > 100).findFirst());
    }

    /** toList() vrací nemodifikovatelný seznam. Výstup: [45, 78] */
    static void ukazkaToList() {
        List<Integer> vysledek = CISLA.stream().limit(2).toList();
        System.out.println(vysledek);
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("forEach", new Ukazka("forEach", Lekce03::ukazkaForEach));
        katalog.put("count", new Ukazka("count", Lekce03::ukazkaCount));
        katalog.put("sumAverage", new Ukazka("sum a average", Lekce03::ukazkaSumAverage));
        katalog.put("prazdnyPrumer", new Ukazka("průměr prázdného streamu", Lekce03::ukazkaPrazdnyPrumer));
        katalog.put("minMax", new Ukazka("min a max", Lekce03::ukazkaMinMax));
        katalog.put("reduce", new Ukazka("reduce", Lekce03::ukazkaReduce));
        katalog.put("match", new Ukazka("anyMatch, allMatch, noneMatch", Lekce03::ukazkaMatch));
        katalog.put("findFirst", new Ukazka("findFirst", Lekce03::ukazkaFindFirst));
        katalog.put("toList", new Ukazka("toList", Lekce03::ukazkaToList));
        Spoustec.spust("Díl 3 – Terminální operace", katalog, args);
    }
}
