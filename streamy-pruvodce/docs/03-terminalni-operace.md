# Díl 3 – Terminální operace

> Kód: [`Lekce03`](../src/main/java/streamy/dil03/Lekce03.java)
> Spuštění: `java -cp target/classes streamy.dil03.Lekce03 <klíč>` (klíče: `forEach`, `count`, `sumAverage`, `prazdnyPrumer`, `minMax`, `reduce`, `match`, `findFirst`, `toList`)

Vstup ukázek: `List.of(45, 78, 92, 60, 30)`.

| Operace | Vrací | Poznámka | Výsledek |
|---|---|---|---|
| `forEach(akce)` | nic | typicky `System.out::println` | vypíše každý prvek |
| `count()` | `long` | počet prvků | `5` |
| `sum()` | `int` | jen na `IntStream` | `305` |
| `average()` | `OptionalDouble` | jen na `IntStream`; prázdný stream → `empty` | `OptionalDouble[61.0]` |
| `min()` / `max()` | `OptionalInt` (u IntStream) / `Optional` (s Comparatorem) | | `30` / `92` |
| `reduce(0, Integer::sum)` | `int` | skládá prvky do jedné hodnoty | `305` |
| `anyMatch` / `allMatch` / `noneMatch` | `boolean` | aspoň jeden / všechny / žádný | `true false true` |
| `findFirst()` | `Optional` | první prvek (může neexistovat) | `Optional[92]` |
| `toList()` | `List` | **nemodifikovatelný** seznam | |
| `collect(...)` | cokoli | složité výsledky (díl 4) | |

## Průměr – vzor, který budeš psát v testu
```java
double prumer = results.stream()
        .mapToInt(Integer::intValue)   // nebo x -> x ; potřebujeme IntStream
        .average()                     // OptionalDouble (kdyby byl seznam prázdný, nemá co spočítat)
        .orElse(0);                    // náhradní hodnota -> vždy dostaneme double
```
Úloha 1b: `68.625`, Úloha 5b: `287.5`. Prázdný seznam → `orElse(0)` dá `0.0` (klíč `prazdnyPrumer`).

## forEach × toList
* `forEach(System.out::println)` – výpis každého prvku **na samostatný řádek** (vedlejší účinek, nic nevrací),
* `toList()` – vrátí seznam; `System.out.println(seznam)` ho vypíše najednou jako `[a, b, c]`.

V testu záleží na zadání: "vypiš všechny..." → klidně `forEach`, "vytvoř seznam..." → `toList()`.

## Co si zapamatovat
* `count()` vrací **long** (ne int),
* `sum`, `average`, `min`, `max` pro čísla = nejdřív `mapToInt`,
* `average` a `findFirst` vrací **Optional** – vždy vyřeš případ "není hodnota" (`orElse`, `ifPresentOrElse`),
* po terminální operaci je stream spotřebovaný.
