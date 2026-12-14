package streamy.prezentace;

import streamy.spolecne.Spoustec;
import streamy.spolecne.Spoustec.Ukazka;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// Úkoly a řešení z prezentace "1. Streamy" (Jitka Fürbacherová).
// Kód je psaný stejně jako na slajdech: names.stream() ... jeden krok na řádek.
// Spuštění: java -cp target/classes streamy.prezentace.Prezentace <klíč>  (klíč 1, 2, 2b, 3, ... nebo vse)
public class Prezentace {

    // seznam jmen, nad kterým se dělají úkoly 3 až 6b
    static List<String> names = Arrays.asList("Anna", "Petr", "Karel", "Adam", "Eva", "Tereza");

    // ---------- Stream API ----------

    // Úkol 1: seznam čísel 1 až 10, vypsat jen sudá
    static void ukol1() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
    }

    // ---------- Zdroje, IntStream ----------

    // Úkol 2: čísla od 10 do 20 dělitelná 3
    static void ukol2() {
        IntStream.rangeClosed(10, 20)
                .filter(n -> n % 3 == 0)
                .forEach(System.out::println);
    }

    // Úkol 2b: čísla 10-20 do List<Integer> a jejich průměr
    static void ukol2b() {
        List<Integer> cisla = IntStream.rangeClosed(10, 20)
                .boxed()
                .toList();

        double avg = cisla.stream()
                .mapToInt(n -> n)
                .average()
                .orElse(0);
        System.out.println(avg);
    }

    // ---------- map ----------

    // Úkol 3: seznam délek jmen
    static void ukol3() {
        names.stream()
                .map(String::length)
                .forEach(System.out::println);
    }

    // Úkol 3b: jména velkými písmeny, délka alespoň 4 znaky
    static void ukol3b() {
        List<String> longUpperNames = names.stream()
                .filter(name -> name.length() >= 4)
                .map(String::toUpperCase)
                .toList();

        System.out.println(longUpperNames);
    }

    // ---------- collect ----------

    // Úkol 4: seznam prvních písmen jmen
    static void ukol4() {
        List<String> firstLetters = names.stream()
                .map(name -> name.substring(0, 1))
                .toList();

        System.out.println(firstLetters);
    }

    // Úkol 4b: jména spojená do jednoho řetězce (Collectors.joining)
    static void ukol4b() {
        String joined = names.stream()
                .collect(Collectors.joining(", "));

        System.out.println(joined);
    }

    // ---------- count, anyMatch ----------

    // Úkol 5: kolik jmen začíná na A (výsledek typu long)
    static void ukol5() {
        long aCount = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();

        System.out.println(aCount);
    }

    // Úkol 5b: existuje jméno obsahující písmeno e? (boolean)
    static void ukol5b() {
        boolean hasE = names.stream()
                .anyMatch(name -> name.contains("e"));

        System.out.println(hasE);
    }

    // ---------- Optional, findFirst ----------

    // Úkol 6: první jméno delší než 3 znaky jako Optional<String>
    static void ukol6() {
        Optional<String> firstLongName = names.stream()
                .filter(name -> name.length() > 3)
                .findFirst();

        firstLongName.ifPresent(System.out::println);
    }

    // Úkol 6b: první 3 jména delší než 3 znaky (filter + limit)
    static void ukol6b() {
        names.stream()
                .filter(name -> name.length() > 3)
                .limit(3)
                .forEach(System.out::println);
    }

    // ---------- Závěrečný úkol: Person ----------

    static List<Person> people = List.of(
            new Person("Anna", 20),
            new Person("Petr", 17),
            new Person("Karel", 30),
            new Person("Eva", 15),
            new Person("Jan", 45),
            new Person("Tereza", 18),
            new Person("Adam", 52),
            new Person("Lucie", 12),
            new Person("Marek", 33),
            new Person("Zuzana", 28)
    );

    // Jména osob starších než 18 let, seřazená vzestupně podle délky jména
    static void zaverecnyUkol() {
        List<String> adultNames = people.stream()
                .filter(p -> p.getAge() > 18)
                .sorted(Comparator.comparingInt(p -> p.getName().length()))
                .map(Person::getName)
                .toList();

        adultNames.forEach(System.out::println);
    }

    // Průměrný věk dospělých
    static void zaverecnyPrumer() {
        double avgAge = people.stream()
                .filter(p -> p.getAge() > 18)
                .mapToInt(Person::getAge)
                .average()
                .orElse(0);

        System.out.println(avgAge);
    }

    // Rozdělení na dvě skupiny: < 18 a >= 18
    static void zaverecnyRozdeleni() {
        long adults = people.stream()
                .filter(p -> p.getAge() >= 18)
                .count();
        long minors = people.size() - adults;
        System.out.println("dospělí: " + adults + ", nedospělí: " + minors);

        // totéž přímo jako mapa pomocí partitioningBy (true = dospělí)
        Map<Boolean, List<String>> groups = people.stream()
                .collect(Collectors.partitioningBy(
                        p -> p.getAge() >= 18,
                        Collectors.mapping(Person::getName, Collectors.toList())));
        System.out.println(groups);
    }

    // groupingBy: mapa podle věkových dekád (0, 10, 20, ...)
    static void zaverecnyDekady() {
        Map<Integer, List<String>> byDecade = people.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getAge() / 10 * 10,
                        TreeMap::new,
                        Collectors.mapping(Person::getName, Collectors.toList())));

        System.out.println(byDecade);
    }

    // ---------- Další slidy: zdroje streamu, Optional, Comparator ----------

    // Zdroje streamu: kolekce, pole, rozsah, hodnoty, znaky z řetězce
    static void zdroje() {
        List<String> list = List.of("a", "b");
        Set<Integer> set = Set.of(1, 2, 3);
        Queue<Double> queue = new LinkedList<>();
        int[] numbers = {1, 2, 3};
        String text = "Java";

        System.out.println(list.stream().count());                 // 2
        System.out.println(set.stream().count());                  // 3
        System.out.println(queue.stream().count());                // 0
        System.out.println(Arrays.stream(numbers).sum());          // 6
        System.out.println(IntStream.range(1, 5).boxed().toList());        // [1, 2, 3, 4]
        System.out.println(IntStream.rangeClosed(1, 5).boxed().toList());  // [1, 2, 3, 4, 5]
        System.out.println(Stream.of("jeden", "dva", "tri").toList());     // [jeden, dva, tri]
        System.out.println(text.chars().boxed().toList());                 // kódy UTF-16: [74, 97, 118, 97]
        System.out.println(list.parallelStream().count());                 // paralelní stream: 2
    }

    // Optional: vytvoření, orElse, ifPresent, map
    static void optional() {
        Optional<String> o1 = Optional.of("Ahoj");
        Optional<String> empty = Optional.empty();
        Optional<String> name = Optional.of("Honza");

        System.out.println(o1);                              // Optional[Ahoj]
        System.out.println(name.orElse("nic"));              // Honza
        System.out.println(empty.orElse("nic"));             // nic
        name.ifPresent(n -> System.out.println("Jmeno: " + n));

        String upper = name
                .map(String::toUpperCase)
                .orElse("NIC");
        System.out.println(upper);                           // HONZA
    }

    // Comparator: řazení podle délky a podle posledního znaku
    static void comparator() {
        System.out.println("podle délky:");
        names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .forEach(System.out::println);

        System.out.println("podle posledního znaku:");
        names.stream()
                .sorted(Comparator.comparing(
                        s -> s.charAt(s.length() - 1)))
                .forEach(System.out::println);
    }

    // Práce se streamem: zdroj -> mezilehlé -> terminální
    static void pipeline() {
        List<String> result = names.stream()                 // zdroj
                .filter(n -> n.length() > 3)                 // mezilehlá
                .map(String::toUpperCase)                    // mezilehlá
                .sorted()                                    // mezilehlá
                .collect(Collectors.toList());               // terminální

        System.out.println(result);
    }


    public static void main(String[] args) {
        Map<String, Ukazka> katalog = new LinkedHashMap<>();
        katalog.put("1", new Ukazka("Úkol 1: sudá čísla 1-10", Prezentace::ukol1));
        katalog.put("2", new Ukazka("Úkol 2: čísla 10-20 dělitelná 3", Prezentace::ukol2));
        katalog.put("2b", new Ukazka("Úkol 2b: průměr čísel 10-20", Prezentace::ukol2b));
        katalog.put("3", new Ukazka("Úkol 3: délky jmen", Prezentace::ukol3));
        katalog.put("3b", new Ukazka("Úkol 3b: velká písmena, délka >= 4", Prezentace::ukol3b));
        katalog.put("4", new Ukazka("Úkol 4: první písmena jmen", Prezentace::ukol4));
        katalog.put("4b", new Ukazka("Úkol 4b: Collectors.joining", Prezentace::ukol4b));
        katalog.put("5", new Ukazka("Úkol 5: počet jmen na A", Prezentace::ukol5));
        katalog.put("5b", new Ukazka("Úkol 5b: existuje jméno s e", Prezentace::ukol5b));
        katalog.put("6", new Ukazka("Úkol 6: první jméno delší než 3", Prezentace::ukol6));
        katalog.put("6b", new Ukazka("Úkol 6b: první 3 jména delší než 3", Prezentace::ukol6b));
        katalog.put("zaverecny", new Ukazka("Závěrečný úkol: dospělí seřazení podle délky jména", Prezentace::zaverecnyUkol));
        katalog.put("prumer", new Ukazka("Závěrečný úkol: průměrný věk dospělých", Prezentace::zaverecnyPrumer));
        katalog.put("rozdeleni", new Ukazka("Závěrečný úkol: <18 a >=18", Prezentace::zaverecnyRozdeleni));
        katalog.put("dekady", new Ukazka("Závěrečný úkol: groupingBy podle dekád", Prezentace::zaverecnyDekady));
        katalog.put("zdroje", new Ukazka("Zdroje streamů", Prezentace::zdroje));
        katalog.put("optional", new Ukazka("Optional", Prezentace::optional));
        katalog.put("comparator", new Ukazka("Comparator", Prezentace::comparator));
        katalog.put("pipeline", new Ukazka("Práce se Streamem", Prezentace::pipeline));
        Spoustec.spust("Prezentace 1. Streamy – úkoly a řešení", katalog, args);
    }
}
