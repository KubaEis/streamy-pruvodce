package streamy.opacko;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Řešení "Opáčka na test – Java Stream API" (zadání: PDF, 6 úloh).
 *
 * <p>Každá úloha má vlastní blok: vstupní data, řešení po podúkolech (a, b, c) a přehledný výpis
 * s nadpisem "Úloha X". Metody s výsledkem (např. {@link #vyborne}) jsou oddělené od výpisu,
 * aby je šlo testovat; výpis dělá metoda {@code uloha1()} až {@code uloha6()}.
 * Postup myšlení u každé úlohy najdeš v docs/07-opacko-na-test.md.</p>
 *
 * <p>Spuštění: {@code java -cp target/classes streamy.opacko.Opacko vse} (nebo klíč 1 až 6).</p>
 */
public class Opacko {

    // ================= Úloha 1: Hodnocení testu =================

    static final List<Integer> RESULTS = List.of(45, 78, 92, 60, 30, 89, 100, 55);

    /** 1a – výsledky "výborně" (více než 90). */
    static List<Integer> vyborne(List<Integer> results) {
        return results.stream()
                .filter(x -> x > 90)
                .toList();
    }

    /** 1b – průměrný počet bodů (prázdný seznam -> 0). */
    static double prumerBodu(List<Integer> results) {
        return results.stream()
                .mapToInt(Integer::intValue)    // IntStream má average()
                .average()                      // OptionalDouble
                .orElse(0);
    }

    /** Převod bodů na slovní hodnocení. */
    static String znamka(int body) {
        if (body < 50) return "nedostatečně";
        if (body < 65) return "dostatečně";
        if (body < 80) return "dobře";
        if (body < 90) return "chvalitebně";
        return "výborně";
    }

    /** 1c – "slovní hodnocení - počet bodů" pro každý výsledek. */
    static List<String> slovniHodnoceni(List<Integer> results) {
        return results.stream()
                .map(x -> znamka(x) + " - " + x)
                .toList();
    }

    static void uloha1() {
        System.out.println("===== Úloha 1: Hodnocení testu =====");
        System.out.println("1a) Výsledky 'výborně' (> 90):");
        vyborne(RESULTS).forEach(x -> System.out.println("    " + x));
        System.out.println("1b) Průměr bodů: " + prumerBodu(RESULTS));
        System.out.println("1c) Slovní hodnocení:");
        slovniHodnoceni(RESULTS).forEach(x -> System.out.println("    " + x));
    }

    // ================= Úloha 2: Textová transformace =================

    static final String TEXT = "Stream API v jazyce Java je mocný nástroj.";

    /** Rozdělení textu na slova (tečka na konci zůstává u posledního slova). */
    static List<String> slova(String text) {
        return List.of(text.split(" "));
    }

    /** 2a – slova s délkou alespoň 5 znaků. */
    static List<String> dlouhaSlova(String text) {
        return slova(text).stream()
                .filter(s -> s.length() >= 5)
                .toList();
    }

    /** 2b – délky všech slov. */
    static List<Integer> delkySlov(String text) {
        return slova(text).stream()
                .map(String::length)
                .toList();
    }

    /** 2c – velká písmena, bez slov kratších než 4 znaky. */
    static List<String> velkaSlova(String text) {
        return slova(text).stream()
                .filter(s -> s.length() >= 4)
                .map(String::toUpperCase)
                .toList();
    }

    static void uloha2() {
        System.out.println("===== Úloha 2: Textová transformace =====");
        System.out.println("2a) Slova s délkou >= 5:");
        dlouhaSlova(TEXT).forEach(s -> System.out.println("    " + s));
        System.out.println("2b) Délky slov: " + delkySlov(TEXT));
        System.out.println("2c) Velká písmena, slova >= 4 znaky: " + velkaSlova(TEXT));
    }

    // ================= Úloha 3: Telefonní seznam =================

    static final List<String> ENTRIES = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");

    static String jmeno(String zaznam) {
        return zaznam.split(":")[0];
    }

    static String cislo(String zaznam) {
        return zaznam.split(":")[1];
    }

    /** 3a – unikátní jména (pořadí prvního výskytu). */
    static List<String> unikatniJmena(List<String> entries) {
        return entries.stream()
                .map(Opacko::jmeno)
                .distinct()
                .toList();
    }

    /** 3b – mapa jméno -> seznam čísel (LinkedHashMap kvůli stabilnímu pořadí výpisu). */
    static Map<String, List<String>> cislaPodleJmena(List<String> entries) {
        return entries.stream()
                .collect(Collectors.groupingBy(
                        Opacko::jmeno,                                       // klíč
                        LinkedHashMap::new,                                  // typ mapy
                        Collectors.mapping(Opacko::cislo, Collectors.toList()))); // hodnota
    }

    /** 3c – počet různých lidí. */
    static long pocetLidi(List<String> entries) {
        return entries.stream()
                .map(Opacko::jmeno)
                .distinct()
                .count();
    }

    static void uloha3() {
        System.out.println("===== Úloha 3: Telefonní seznam =====");
        System.out.println("3a) Unikátní jména: " + unikatniJmena(ENTRIES));
        System.out.println("3b) Jméno -> čísla: " + cislaPodleJmena(ENTRIES));
        System.out.println("3c) Počet různých lidí: " + pocetLidi(ENTRIES));
    }

    // ================= Úloha 4: Práce s Optional =================

    static final List<Integer> NUMBERS = List.of(7, 2, 9, 4, 10, 3);

    /** 4a – první sudé číslo větší než 5. */
    static Optional<Integer> prvniSudeVetsiNez5(List<Integer> numbers) {
        return numbers.stream()
                .filter(x -> x % 2 == 0 && x > 5)
                .findFirst();
    }

    static void uloha4() {
        System.out.println("===== Úloha 4: Práce s Optional =====");
        Optional<Integer> number = prvniSudeVetsiNez5(NUMBERS);
        System.out.println("4a) První sudé číslo > 5: " + number);
        System.out.print("4b) Dvojnásobek: ");
        number.ifPresentOrElse(
                x -> System.out.println(x * 2),
                () -> System.out.println("nenalezeno"));
    }

    // ================= Úloha 5: Knihy v knihovně =================

    static final List<Book> BOOKS = List.of(
            new Book("Java základy", 300),
            new Book("Stream API", 180),
            new Book("Algoritmy", 450),
            new Book("Testování", 220)
    );

    /** 5a – názvy knih s více než 200 stranami, od nejdelší. */
    static List<String> nazvyDlouhychKnih(List<Book> books) {
        return books.stream()
                .filter(b -> b.getPages() > 200)
                .sorted(Comparator.comparing(Book::getPages).reversed())
                .map(Book::getTitle)
                .toList();
    }

    /** 5b – průměrný počet stran. */
    static double prumerStran(List<Book> books) {
        return books.stream()
                .mapToInt(Book::getPages)
                .average()
                .orElse(0);
    }

    static void uloha5() {
        System.out.println("===== Úloha 5: Knihy v knihovně =====");
        System.out.println("5a) Knihy > 200 stran (sestupně podle stran):");
        nazvyDlouhychKnih(BOOKS).forEach(t -> System.out.println("    " + t));
        System.out.println("5b) Průměrný počet stran: " + prumerStran(BOOKS));
    }

    // ================= Úloha 6 (bonus): Jména podle posledního písmene =================

    static final List<String> NAMES = List.of("Eva", "Adam", "Tereza", "Radim", "Jan", "Marek");

    /** 6 – řazení podle posledního znaku (shodná písmena zůstanou v původním pořadí: sorted je stabilní). */
    static List<String> podlePosledniho(List<String> names) {
        return names.stream()
                .sorted(Comparator.comparing(n -> n.charAt(n.length() - 1)))
                .toList();
    }

    static void uloha6() {
        System.out.println("===== Úloha 6 (bonus): Jména podle posledního písmene =====");
        System.out.println("6) " + podlePosledniho(NAMES));
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("1", new Ukazka("Hodnocení testu", Opacko::uloha1));
        katalog.put("2", new Ukazka("Textová transformace", Opacko::uloha2));
        katalog.put("3", new Ukazka("Telefonní seznam", Opacko::uloha3));
        katalog.put("4", new Ukazka("Práce s Optional", Opacko::uloha4));
        katalog.put("5", new Ukazka("Knihy v knihovně", Opacko::uloha5));
        katalog.put("6", new Ukazka("Bonus: jména podle posledního písmene", Opacko::uloha6));
        Spoustec.spust("Opáčko na test – Java Stream API", katalog, args);
    }
}
