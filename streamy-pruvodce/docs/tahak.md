# Taháček – Stream API na jedné stránce

## Zdroje
| Co mám | Jak vytvořit stream |
|---|---|
| `List`, `Set` | `kolekce.stream()` |
| pole `String[]` | `Arrays.stream(pole)` |
| hodnoty | `Stream.of("a", "b")` |
| rozsah čísel | `IntStream.rangeClosed(1, 5)` |
| text na slova | `Arrays.stream(text.split(" "))` |

## Mezilehlé (vrací Stream)
`filter(p)` výběr · `map(f)` převod · `distinct()` bez duplicit · `sorted()`/`sorted(cmp)` řazení · `limit(n)` · `skip(n)` · `flatMap` · `mapToInt` · `peek` (ladění)

## Terminální (spustí výpočet)
`forEach(akce)` · `toList()` · `collect(...)` · `count()` (long) · `sum()` · `average()` (OptionalDouble) · `min()`/`max()` · `reduce` · `anyMatch`/`allMatch`/`noneMatch` · `findFirst()` (Optional)

## Hotové vzory pro test

```java
// Výpis podle podmínky
list.stream().filter(x -> x > 90).forEach(System.out::println);

// Průměr
double avg = list.stream().mapToInt(Integer::intValue).average().orElse(0);

// Převod na jiný seznam
List<String> out = list.stream().map(x -> "text " + x).toList();

// Unikátní hodnoty a počet
list.stream().map(f).distinct().toList();   list.stream().map(f).distinct().count();

// Seskupení: klíč -> seznam hodnot
Map<String, List<String>> m = list.stream().collect(Collectors.groupingBy(
        x -> x.split(":")[0], Collectors.mapping(x -> x.split(":")[1], Collectors.toList())));

// První odpovídající (Optional)
Optional<Integer> n = list.stream().filter(x -> x % 2 == 0 && x > 5).findFirst();
n.ifPresentOrElse(x -> System.out.println(x * 2), () -> System.out.println("nenalezeno"));

// Řazení objektů sestupně podle vlastnosti, potom jen názvy
books.stream().filter(b -> b.getPages() > 200)
     .sorted(Comparator.comparing(Book::getPages).reversed())
     .map(Book::getTitle).forEach(System.out::println);

// Řazení podle posledního znaku
names.stream().sorted(Comparator.comparing(n -> n.charAt(n.length() - 1))).toList();
```

## Zkratky zápisu
| Dlouhý zápis | Reference na metodu |
|---|---|
| `x -> x.length()` | `String::length` |
| `x -> x.toUpperCase()` | `String::toUpperCase` |
| `x -> System.out.println(x)` | `System.out::println` |
| `x -> x.getPages()` | `Book::getPages` |
| `x -> x` (Integer na int) | `Integer::intValue` |

## Nejčastější chyby
| Chyba | Oprava |
|---|---|
| `list.stream().sum()` nejde | nejdřív `.mapToInt(x -> x)` |
| vypíše se `Optional[10]` | použij `orElse`, `ifPresent`, `ifPresentOrElse` |
| `.map(Book::getTitle).sorted(... getPages)` | `sorted` před `map`, jinak už nemáš knihy |
| `stream` použit podruhé | `IllegalStateException`, vytvoř nový stream |
| `groupingBy` bez `mapping` | v hodnotách jsou celé původní prvky |
| `x > 90` vs `x >= 90` | čti zadání: "více než" = `>`, "alespoň" = `>=` |
| `toMap` s duplicitním klíčem | `groupingBy`, nebo třetí argument se sloučením |
| `List.of(...)` nelze měnit | `toList()` také vrací nemodifikovatelný seznam |
| tečka v `"nástroj."` | `split(" ")` ji nechá u slova; délka 8 |
