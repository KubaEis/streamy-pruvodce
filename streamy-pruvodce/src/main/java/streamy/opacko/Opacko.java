package streamy.opacko;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.*;
import java.util.stream.Collectors;

// Řešení "Opáčka na test - Java Stream API" (6 úloh), psané stylem z prezentací:
// krátké lambdy, jeden krok streamu na řádek, System.out::println, bez pomocných metod.
// Každá úloha je v samostatné metodě a výpis má nadpis "Úloha X".
// Spuštění: java -cp target/classes streamy.opacko.Opacko <klíč 1 až 6 nebo vse>
public class Opacko {

    // ===== Úloha 1: Hodnocení testu =====
    static void uloha1() {
        System.out.println("===== Úloha 1: Hodnocení testu =====");
        List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);

        // 1a - výsledky větší než 90
        System.out.println("Úloha 1a:");
        results.stream()
                .filter(x -> x > 90)
                .forEach(System.out::println);

        // 1b - průměrný počet bodů
        double average = results.stream()
                .mapToInt(x -> x)
                .average()
                .orElse(0);
        System.out.println("Úloha 1b: " + average);

        // 1c - slovní hodnocení ve formátu "hodnocení - body"
        List<String> grades = results.stream()
                .map(x -> {
                    if (x < 50) return "nedostatečně - " + x;
                    if (x < 65) return "dostatečně - " + x;
                    if (x < 80) return "dobře - " + x;
                    if (x < 90) return "chvalitebně - " + x;
                    return "výborně - " + x;
                })
                .toList();
        System.out.println("Úloha 1c:");
        grades.forEach(System.out::println);
    }

    // ===== Úloha 2: Textová transformace =====
    static void uloha2() {
        System.out.println("===== Úloha 2: Textová transformace =====");
        String text = "Stream API v jazyce Java je mocný nástroj.";
        String[] words = text.split(" ");

        // 2a - slova s délkou alespoň 5 znaků
        System.out.println("Úloha 2a:");
        Arrays.stream(words)
                .filter(x -> x.length() >= 5)
                .forEach(System.out::println);

        // 2b - seznam délek všech slov
        List<Integer> lengths = Arrays.stream(words)
                .map(String::length)
                .toList();
        System.out.println("Úloha 2b: " + lengths);

        // 2c - velká písmena, bez slov kratších než 4 znaky
        List<String> upperWords = Arrays.stream(words)
                .filter(x -> x.length() >= 4)
                .map(String::toUpperCase)
                .toList();
        System.out.println("Úloha 2c: " + upperWords);
    }

    // ===== Úloha 3: Telefonní seznam =====
    static void uloha3() {
        System.out.println("===== Úloha 3: Telefonní seznam =====");
        List<String> entries = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");

        // 3a - unikátní jména
        List<String> uniqueNames = entries.stream()
                .map(x -> x.split(":")[0])
                .distinct()
                .toList();
        System.out.println("Úloha 3a: " + uniqueNames);

        // 3b - mapa: jméno -> seznam čísel
        Map<String, List<String>> phones = entries.stream()
                .collect(Collectors.groupingBy(
                        x -> x.split(":")[0],
                        LinkedHashMap::new,
                        Collectors.mapping(x -> x.split(":")[1], Collectors.toList())));
        System.out.println("Úloha 3b: " + phones);

        // 3c - počet různých lidí
        long count = entries.stream()
                .map(x -> x.split(":")[0])
                .distinct()
                .count();
        System.out.println("Úloha 3c: " + count);
    }

    // ===== Úloha 4: Práce s Optional =====
    static void uloha4() {
        System.out.println("===== Úloha 4: Práce s Optional =====");
        List<Integer> numbers = List.of(7, 2, 9, 4, 10, 3);

        // 4a - první sudé číslo větší než 5
        Optional<Integer> number = numbers.stream()
                .filter(x -> x % 2 == 0 && x > 5)
                .findFirst();
        System.out.println("Úloha 4a: " + number);

        // 4b - dvojnásobek, jinak "nenalezeno"
        System.out.println("Úloha 4b:");
        number.ifPresentOrElse(
                x -> System.out.println(x * 2),
                () -> System.out.println("nenalezeno"));
    }

    // ===== Úloha 5: Knihy v knihovně =====
    static void uloha5() {
        System.out.println("===== Úloha 5: Knihy v knihovně =====");
        List<Book> books = List.of(
                new Book("Java základy", 300),
                new Book("Stream API", 180),
                new Book("Algoritmy", 450),
                new Book("Testování", 220)
        );

        // 5a - názvy knih nad 200 stran, od nejdelší
        System.out.println("Úloha 5a:");
        books.stream()
                .filter(b -> b.getPages() > 200)
                .sorted(Comparator.comparingInt(Book::getPages).reversed())
                .map(Book::getTitle)
                .forEach(System.out::println);

        // 5b - průměrný počet stran
        double averagePages = books.stream()
                .mapToInt(Book::getPages)
                .average()
                .orElse(0);
        System.out.println("Úloha 5b: " + averagePages);
    }

    // ===== Úloha 6 (bonus): Jména podle posledního písmene =====
    static void uloha6() {
        System.out.println("===== Úloha 6 (bonus): Jména podle posledního písmene =====");
        List<String> names = List.of("Eva", "Adam", "Tereza", "Radim", "Jan", "Marek");

        List<String> sortedNames = names.stream()
                .sorted(Comparator.comparing(s -> s.charAt(s.length() - 1)))
                .toList();
        System.out.println("Úloha 6: " + sortedNames);
    }

    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("1", new Ukazka("Hodnocení testu", Opacko::uloha1));
        katalog.put("2", new Ukazka("Textová transformace", Opacko::uloha2));
        katalog.put("3", new Ukazka("Telefonní seznam", Opacko::uloha3));
        katalog.put("4", new Ukazka("Práce s Optional", Opacko::uloha4));
        katalog.put("5", new Ukazka("Knihy v knihovně", Opacko::uloha5));
        katalog.put("6", new Ukazka("Bonus: jména podle posledního písmene", Opacko::uloha6));
        Spoustec.spust("Opáčko na test - Java Stream API", katalog, args);
    }
}
