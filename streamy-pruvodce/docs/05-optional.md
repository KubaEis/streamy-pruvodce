# Díl 5 – Optional

> Kód: [`Lekce05`](../src/main/java/streamy/dil05/Lekce05.java)
> Spuštění: `java -cp target/classes streamy.dil05.Lekce05 <klíč>` (klíče: `vytvoreni`, `zeStreamu`, `isPresent`, `orElse`, `ifPresent`, `ifPresentOrElse`, `mapFilter`, `orElseThrow`)

`Optional<T>` je **krabička, která buď obsahuje hodnotu, nebo je prázdná**. Říká: "výsledek možná neexistuje, postarej se o to."
Místo `null` a `NullPointerException` tak máš ošetření v typu.

## Odkud se Optional bere
`findFirst()`, `findAny()`, `min()`, `max()`, `reduce(...)` (bez počáteční hodnoty), `average()` (jako `OptionalDouble`).

## Práce s Optionalem

| Metoda | Co dělá | Příklad |
|---|---|---|
| `Optional.of(x)` | krabička s hodnotou (`x` nesmí být `null`) | `Optional[5]` |
| `Optional.empty()` | prázdná krabička | `Optional.empty` |
| `Optional.ofNullable(x)` | `x == null` → prázdná | `Optional.empty` |
| `isPresent()` / `isEmpty()` | je / není hodnota | `true` / `false` |
| `orElse(náhrada)` | hodnota, nebo náhrada | `.orElse(-1)` |
| `ifPresent(akce)` | akce jen pokud hodnota existuje | |
| `ifPresentOrElse(akce, jinak)` | akce pro obě možnosti | |
| `map(f)` / `filter(p)` | transformace / filtr uvnitř krabičky | `Optional[20]` |
| `orElseThrow()` | hodnota, nebo `NoSuchElementException` | |
| `get()` | hodnota, nebo výjimka – **vyhýbej se, nejdřív ověř** | |

## Úloha 4 – celé řešení
```java
// 4a) první sudé číslo > 5
Optional<Integer> number = numbers.stream()
        .filter(x -> x % 2 == 0 && x > 5)
        .findFirst();
// 4b) dvojnásobek, jinak "nenalezeno"
number.ifPresentOrElse(
        x -> System.out.println(x * 2),          // hodnota existuje
        () -> System.out.println("nenalezeno")   // hodnota neexistuje (lambda bez parametrů)
);
```
Pro `List.of(7, 2, 9, 4, 10, 3)`: sudá čísla jsou 2, 4, 10 → větší než 5 je jen `10` → `Optional[10]` a výpis `20`.
Pozor: `7` a `9` nejsou sudá, `2` a `4` nejsou větší než 5 – proto ne `7`.

Alternativa na jeden řádek: `System.out.println(number.map(x -> x * 2).map(String::valueOf).orElse("nenalezeno"));`

## Časté chyby
* `System.out.println(number)` vypíše **`Optional[10]`**, ne `10`. Hodnotu dostaneš přes `get()`/`orElse(...)`/`ifPresent...`.
* `number.get()` na prázdném Optionalu → `NoSuchElementException`.
* `ifPresentOrElse` má **dva** argumenty: `Consumer` a `Runnable` (`() -> ...`).

## Co si zapamatovat
* Optional = "může chybět", `ifPresentOrElse` je přesně to, co zadání úlohy 4b chce,
* `orElse` pro náhradní hodnotu, `ifPresent` když stačí akce jen při existenci hodnoty.
