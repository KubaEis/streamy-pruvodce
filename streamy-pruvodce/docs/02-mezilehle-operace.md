# Díl 2 – Mezilehlé operace

> Kód: [`Lekce02`](../src/main/java/streamy/dil02/Lekce02.java)
> Spuštění: `java -cp target/classes streamy.dil02.Lekce02 <klíč>` (klíče: `filter`, `map`, `mapTyp`, `distinct`, `sorted`, `limitSkip`, `retezeni`, `text`, `flatMap`, `mapToInt`)

Vstup ukázek: `List.of(5, 3, 8, 3, 1, 8, 10)`.

| Operace | Co dělá | Příklad | Výsledek |
|---|---|---|---|
| `filter(podmínka)` | ponechá prvky, pro které platí podmínka | `.filter(n -> n > 5)` | `[8, 8, 10]` |
| `map(funkce)` | každý prvek **převede** (počet stejný, typ se může změnit) | `.map(n -> n * 2)` | `[10, 6, 16, 6, 2, 16, 20]` |
| `distinct()` | odstraní duplicity (první výskyt zůstane) | `.distinct()` | `[5, 3, 8, 1, 10]` |
| `sorted()` | přirozené řazení | `.sorted()` | `[1, 3, 3, 5, 8, 8, 10]` |
| `sorted(comparator)` | řazení podle pravidla (díl 6) | | |
| `limit(n)` | prvních `n` | `.limit(3)` | `[5, 3, 8]` |
| `skip(n)` | přeskočí prvních `n` | `.skip(3)` | `[3, 1, 8, 10]` |
| `flatMap` | "zploští" více streamů do jednoho | `.flatMap(List::stream)` | `[a, b, c, d]` |
| `mapToInt` | převede na `IntStream` (umí `sum`, `average`, `max`) | `.mapToInt(Integer::intValue)` | |

## filter × map – nejčastější zmatek
* `filter` **vybírá** (podmínka vrací `boolean`, prvky se nemění),
* `map` **převádí** (funkce vrací novou hodnotu, počet prvků zůstává).

```java
List<Integer> delky = slova.stream().map(String::length).toList();   // ["Eva","Adam"] -> [3, 4]
```

## Řetězení – pořadí je důležité
```java
CISLA.stream()
     .filter(n -> n > 5)    // 8, 8, 10
     .distinct()            // 8, 10
     .map(n -> n * n)       // 64, 100
     .toList();             // [64, 100]
```
Klíč `retezeni`. Když prohodíš `filter` a `map`, může vyjít jiný výsledek (filtruješ jiné hodnoty).

## Text na slova (Úloha 2)
```java
String[] slova = text.split(" ");          // pole slov (rozdělení podle mezery)
Arrays.stream(slova)                        // pole -> stream
List.of(text.split(" ")).stream()           // nebo přes List.of
```
Pozor: `split(" ")` nechá **tečku přilepenou** k poslednímu slovu (`"nástroj."` má 8 znaků, ne 7). Klíč `text`.

## mapToInt a primitivní streamy
`Stream<Integer>` nemá `sum()` ani `average()`. Převeď ho: `.mapToInt(x -> x)` (nebo `Integer::intValue`) → `IntStream`.
Podrobně v dílu 3.

## Co si zapamatovat
* `filter` = výběr, `map` = převod, `distinct` = bez duplicit, `sorted` = řazení, `limit/skip` = výřez,
* `.map(String::length)`, `.map(String::toUpperCase)` jsou typické v testu,
* mezilehlé operace nic nespustí – potřebuješ terminální.
