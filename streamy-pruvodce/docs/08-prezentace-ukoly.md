# Úkoly z prezentace "1. Streamy" – řešení

> Zdroj: prezentace *1. Streamy* (Jitka Fürbacherová, Java 4.I) a její verze s řešeními.
> Kód: [`Prezentace`](../src/main/java/streamy/prezentace/Prezentace.java), [`Person`](../src/main/java/streamy/prezentace/Person.java) · testy: [`PrezentaceTest`](../src/test/java/streamy/prezentace/PrezentaceTest.java)
> Spuštění: `java -cp target/classes streamy.prezentace.Prezentace <klíč>` (klíče: `1`, `2`, `2b`, `3`, `3b`, `4`, `4b`, `5`, `5b`, `6`, `6b`, `zaverecny`, `prumer`, `rozdeleni`, `dekady`, `zdroje`, `optional`, `comparator`, `pipeline`)

Kód v celém projektu je psaný **stejně jako na slajdech**: `names.stream()` a každý krok na samostatném řádku,
krátké lambdy (`n`, `name`, `p`), reference na metody (`String::length`, `System.out::println`) a výsledek do pojmenované proměnné.

Seznam jmen pro úkoly 3 až 6b: `Arrays.asList("Anna", "Petr", "Karel", "Adam", "Eva", "Tereza")`.

| Úkol | Zadání | Řešení | Výstup |
|---|---|---|---|
| 1 | sudá čísla ze seznamu 1-10 | `numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println)` | 2 4 6 8 10 |
| 2 | čísla 10-20 dělitelná 3 | `IntStream.rangeClosed(10, 20).filter(n -> n % 3 == 0).forEach(...)` | 12 15 18 |
| 2b | čísla 10-20 do `List<Integer>` a průměr | `.boxed().toList()`, pak `.mapToInt(n -> n).average().orElse(0)` | 15.0 |
| 3 | délky jmen | `names.stream().map(String::length)` | 4 4 5 4 3 6 |
| 3b | velká písmena, délka >= 4 | `.filter(name -> name.length() >= 4).map(String::toUpperCase).toList()` | `[ANNA, PETR, KAREL, ADAM, TEREZA]` |
| 4 | první písmena jmen | `.map(name -> name.substring(0, 1)).toList()` | `[A, P, K, A, E, T]` |
| 4b | jména do jednoho řetězce | `.collect(Collectors.joining(", "))` | `Anna, Petr, Karel, Adam, Eva, Tereza` |
| 5 | kolik jmen začíná na A (`long`) | `.filter(name -> name.startsWith("A")).count()` | 2 |
| 5b | existuje jméno s písmenem e (`boolean`) | `.anyMatch(name -> name.contains("e"))` | true |
| 6 | první jméno delší než 3 (`Optional<String>`) | `.filter(name -> name.length() > 3).findFirst()` | Anna |
| 6b | první 3 jména delší než 3 | `.filter(...).limit(3).forEach(...)` | Anna Petr Karel |

## Závěrečný úkol (třída `Person`)
`Person` má `name`, `age`, konstruktor a gettery (`getName`, `getAge`). V seznamu je 10 osob.

```java
// jména osob starších než 18 let, seřazená vzestupně podle délky jména
List<String> adultNames = people.stream()
        .filter(p -> p.getAge() > 18)
        .sorted(Comparator.comparingInt(p -> p.getName().length()))
        .map(Person::getName)
        .toList();

// průměrný věk dospělých
double avgAge = people.stream()
        .filter(p -> p.getAge() > 18)
        .mapToInt(Person::getAge)
        .average()
        .orElse(0);

// rozdělení na < 18 a >= 18 (na slajdu: count a odečtení)
long adults = people.stream().filter(p -> p.getAge() >= 18).count();
long minors = people.size() - adults;
// stejně jako mapa: Collectors.partitioningBy(p -> p.getAge() >= 18)

// mapa podle věkových dekád
Map<Integer, List<String>> byDecade = people.stream()
        .collect(Collectors.groupingBy(
                p -> p.getAge() / 10 * 10,                       // 17 -> 10, 20 -> 20, 45 -> 40
                TreeMap::new,                                    // řazené klíče
                Collectors.mapping(Person::getName, Collectors.toList())));
```
Výstup `dekady`: `{10=[Petr, Eva, Tereza, Lucie], 20=[Anna, Zuzana], 30=[Karel, Marek], 40=[Jan], 50=[Adam]}`.

Poznámka k hranici: na slajdech je "starší než 18" = `> 18` (Tereza s 18 se nevypíše), ale při dělení na dospělé/nedospělé je `>= 18`.
Při řazení "podle nějaké vlastnosti" (zadání) můžeš místo délky jména použít např. `Person::getAge`.

## Další slajdy
* **Zdroje** (`zdroje`): `List/Set/Queue.stream()`, `Arrays.stream(pole)`, `IntStream.range` (bez horní meze) × `rangeClosed` (včetně),
  `parallelStream()`, `Stream.of(...)`, `text.chars()` (kódy UTF-16: `"Java"` → 74, 97, 118, 97).
* **Optional** (`optional`): `Optional.of`, `Optional.empty`, `orElse`, `ifPresent`, `map(...).orElse(...)`, `isPresent`, `orElseThrow`.
* **Comparator** (`comparator`): `Comparator.comparingInt(String::length)` a `Comparator.comparing(s -> s.charAt(s.length() - 1))`.
* **Práce se streamem** (`pipeline`): zdroj → mezilehlé (`filter`, `map`, `sorted`) → terminální (`collect(Collectors.toList())`).

## Co si zapamatovat
* `range(1, 5)` = 1, 2, 3, 4; `rangeClosed(1, 5)` = 1 až 5,
* `IntStream.average()` rovnou, `Stream<Integer>` nejdřív `mapToInt`,
* `count()` vrací `long`, `anyMatch` vrací `boolean`, `findFirst` vrací `Optional`,
* `limit` až po `filter` (jinak bys limitoval i prvky, které se vyfiltrují).
