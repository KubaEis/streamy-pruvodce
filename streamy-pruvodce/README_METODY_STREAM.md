# Metody Stream API – přehled všech metod s vysvětlením

Referenční příručka: každá metoda má **co dělá**, **vstup a výstup**, **příklad** a **výsledek**.
Hledej podle tabulky obsahu. Ukázky používají tyto proměnné:

```java
List<String>  names = List.of("Anna", "Petr", "Karel", "Adam", "Eva");
List<Integer> nums  = List.of(5, 3, 8, 3, 1);
```

## Obsah
1. [Jak číst tuto příručku](#1-jak-číst-tuto-příručku)
2. [Zdroje (jak vytvořit stream)](#2-zdroje-jak-vytvořit-stream)
3. [Mezilehlé operace](#3-mezilehlé-operace)
4. [Terminální operace](#4-terminální-operace)
5. [Primitivní streamy (`IntStream`)](#5-primitivní-streamy-intstream)
6. [Collectors (`collect`)](#6-collectors-collect)
7. [Optional](#7-optional)
8. [Comparator](#8-comparator)
9. [Rychlá orientace: co použít kdy](#9-rychlá-orientace-co-použít-kdy)

---

## 1. Jak číst tuto příručku

Stream má tři části: **zdroj** → **mezilehlé operace** (vrací stream) → **terminální operace** (vrací výsledek a spustí výpočet).

```java
names.stream()                       // zdroj
     .filter(n -> n.length() > 3)    // mezilehlá
     .map(String::toUpperCase)       // mezilehlá
     .toList();                      // terminální  ->  [ANNA, PETR, KAREL, ADAM]
```

Typy v signaturách: `Predicate<T>` = lambda `T -> boolean`, `Function<T,R>` = `T -> R`, `Consumer<T>` = `T -> void`,
`Comparator<T>` = `(T, T) -> int`. Podrobněji viz [docs/01](docs/01-zaklady-streamu.md) až [docs/08](docs/08-prezentace-ukoly.md).

---

## 2. Zdroje (jak vytvořit stream)

| Metoda | Co dělá | Příklad | Výsledek |
|---|---|---|---|
| `kolekce.stream()` | stream z `List`, `Set`, `Queue`... | `names.stream()` | stream jmen |
| `kolekce.parallelStream()` | paralelní stream (více vláken) | `names.parallelStream().count()` | `5` |
| `Arrays.stream(pole)` | stream z pole (`String[]`, `int[]`) | `Arrays.stream(new int[]{1, 2, 3}).sum()` | `6` |
| `Stream.of(a, b, c)` | stream přímo z hodnot | `Stream.of("jeden", "dva").toList()` | `[jeden, dva]` |
| `Stream.empty()` | prázdný stream | `Stream.empty().count()` | `0` |
| `Stream.iterate(seed, f)` | nekonečný stream: seed, f(seed), f(f(seed))... (omez `limit`) | `Stream.iterate(1, x -> x * 2).limit(5).toList()` | `[1, 2, 4, 8, 16]` |
| `Stream.generate(supplier)` | nekonečný stream z dodavatele (omez `limit`) | `Stream.generate(() -> "a").limit(3).toList()` | `[a, a, a]` |
| `IntStream.range(a, b)` | čísla od `a` do `b` **bez** `b` | `IntStream.range(1, 5).boxed().toList()` | `[1, 2, 3, 4]` |
| `IntStream.rangeClosed(a, b)` | čísla od `a` do `b` **včetně** `b` | `IntStream.rangeClosed(1, 5).boxed().toList()` | `[1, 2, 3, 4, 5]` |
| `IntStream.of(...)` | `IntStream` z hodnot | `IntStream.of(4, 8).sum()` | `12` |
| `text.chars()` | `IntStream` kódů znaků (UTF-16) | `"Java".chars().boxed().toList()` | `[74, 97, 118, 97]` |
| `"a b c".split(" ")` + `Arrays.stream` | text na slova | `Arrays.stream("a b c".split(" ")).count()` | `3` |

Stream **nemění zdroj** a lze ho **použít jen jednou** (druhá terminální operace → `IllegalStateException`).

---

## 3. Mezilehlé operace

Vrací nový stream, jsou **líné** (nic se neprovede, dokud nepřijde terminální operace).

### `filter(Predicate)` – výběr podle podmínky
Ponechá jen prvky, pro které podmínka vrací `true`. Počet prvků se může zmenšit, prvky se nemění.
```java
nums.stream().filter(n -> n > 3).toList();          // [5, 8]
names.stream().filter(n -> n.startsWith("A")).toList();   // [Anna, Adam]
```

### `map(Function)` – převod každého prvku
Každý prvek převede na nový (může být jiného typu). Počet prvků zůstává.
```java
names.stream().map(String::length).toList();        // [4, 4, 5, 4, 3]
names.stream().map(String::toUpperCase).toList();   // [ANNA, PETR, KAREL, ADAM, EVA]
names.stream().map(n -> n.substring(0, 1)).toList();// [A, P, K, A, E]
```

### `mapToInt(ToIntFunction)` – převod na `IntStream`
Převede stream objektů na stream `int`. Nutné, chceš-li `sum()`, `average()`, `max()`... (viz [kapitola 5](#5-primitivní-streamy-intstream)).
```java
nums.stream().mapToInt(n -> n).sum();               // 20
names.stream().mapToInt(String::length).max().getAsInt();   // 5
```
Podobné: `mapToDouble`, `mapToLong`.

### `flatMap(Function)` – zploštění
Každý prvek převede na **stream** a všechny výsledné streamy spojí do jednoho.
```java
List.of(List.of("a", "b"), List.of("c")).stream().flatMap(List::stream).toList();   // [a, b, c]
```

### `distinct()` – odstranění duplicit
Zachová první výskyt každé hodnoty (podle `equals`).
```java
nums.stream().distinct().toList();                  // [5, 3, 8, 1]
```

### `sorted()` / `sorted(Comparator)` – řazení
Bez argumentu přirozené řazení (čísla vzestupně, texty abecedně). S `Comparator` podle zadaného pravidla. Je **stabilní**.
```java
nums.stream().sorted().toList();                                    // [1, 3, 3, 5, 8]
nums.stream().sorted(Comparator.reverseOrder()).toList();           // [8, 5, 3, 3, 1]
names.stream().sorted(Comparator.comparingInt(String::length)).toList();  // [Eva, Anna, Petr, Adam, Karel]
```

### `limit(n)` – prvních n prvků
```java
nums.stream().limit(2).toList();                    // [5, 3]
```

### `skip(n)` – přeskočí prvních n prvků
```java
nums.stream().skip(2).toList();                     // [8, 3, 1]
```

### `peek(Consumer)` – nahlédnutí (hlavně ladění)
Provede akci s každým prvkem a pošle ho dál beze změny. Neslouží k výpisu výsledku (na to je `forEach`).
```java
nums.stream().peek(n -> System.out.println("vidím " + n)).count();   // vypíše vidím... pro každý prvek (viz poznámka níže)
```
Poznámka: od Javy 9 může `count()` prvky přeskočit, pokud počet zná předem; `peek` se u něj nemusí spustit.

### `takeWhile(Predicate)` / `dropWhile(Predicate)` – podle podmínky od začátku
`takeWhile` bere prvky, **dokud** podmínka platí, a skončí u prvního, který ji porušuje. `dropWhile` je naopak zahazuje a od prvního porušení vrátí zbytek.
```java
nums.stream().takeWhile(n -> n > 2).toList();       // [5, 3, 8, 3]
nums.stream().dropWhile(n -> n > 2).toList();       // [1]
```

### `boxed()` – primitivy na objekty
`IntStream` → `Stream<Integer>`.
```java
IntStream.rangeClosed(10, 12).boxed().toList();     // [10, 11, 12]
```

### `parallel()` / `sequential()` – přepnutí režimu
Přepne stream na paralelní / sekvenční zpracování. Pořadí zaručuje jen `forEachOrdered`.

---

## 4. Terminální operace

Ukončí stream a vrátí výsledek (nebo provede akci). Po ní už se stream znovu nepoužije.

### `forEach(Consumer)` – akce pro každý prvek
```java
nums.stream().forEach(System.out::println);         // 5 3 8 3 1 (každé na řádku)
```
`forEachOrdered` – stejné, ale zachová pořadí i u paralelního streamu.

### `toList()` – výsledek jako seznam
Vrací **nemodifikovatelný** `List` (Java 16+).
```java
names.stream().filter(n -> n.length() == 4).toList();   // [Anna, Petr, Adam]
```

### `collect(Collector)` – sestavení výsledku
Obecná operace (seznam, množina, mapa, text...). Viz [kapitola 6](#6-collectors-collect).
```java
names.stream().collect(Collectors.joining(", "));   // Anna, Petr, Karel, Adam, Eva
```

### `toArray()` – výsledek jako pole
```java
names.stream().toArray(String[]::new);              // pole se 5 jmény
```

### `count()` – počet prvků (`long`)
```java
names.stream().filter(n -> n.startsWith("A")).count();   // 2
```

### `anyMatch` / `allMatch` / `noneMatch` (`Predicate`) – testy nad streamem (`boolean`)
| Metoda | Vrátí `true`, když... | Příklad | Výsledek |
|---|---|---|---|
| `anyMatch(p)` | **aspoň jeden** prvek splňuje p | `names.stream().anyMatch(n -> n.contains("e"))` | `true` (Petr, Karel) |
| `allMatch(p)` | **všechny** prvky splňují p | `names.stream().allMatch(n -> n.length() > 3)` | `false` (Eva má 3) |
| `noneMatch(p)` | **žádný** prvek nesplňuje p | `names.stream().noneMatch(n -> n.isEmpty())` | `true` |

Pozor: `allMatch` na prázdném streamu vrací `true`, `anyMatch` `false`.

### `findFirst()` / `findAny()` – první / libovolný prvek (`Optional`)
`findFirst` vrací první prvek podle pořadí, `findAny` libovolný (hodí se u paralelních streamů). Prázdný stream → `Optional.empty`.
```java
names.stream().filter(n -> n.length() > 4).findFirst();    // Optional[Karel]
names.stream().filter(n -> n.length() > 9).findFirst();    // Optional.empty
```

### `min(Comparator)` / `max(Comparator)` – nejmenší / největší (`Optional`)
```java
nums.stream().max(Integer::compare);                          // Optional[8]
names.stream().min(Comparator.comparingInt(String::length));  // Optional[Eva]
```

### `reduce(...)` – složení prvků do jedné hodnoty
Tvary: `reduce(počáteční, operace)` vrací hodnotu, `reduce(operace)` vrací `Optional`.
```java
nums.stream().reduce(0, Integer::sum);              // 20
nums.stream().reduce(Integer::max);                 // Optional[8]
```

### `iterator()` – klasický iterátor ze streamu (zřídka)

---

## 5. Primitivní streamy (`IntStream`)

`IntStream` (a `LongStream`, `DoubleStream`) pracuje s primitivy bez obalení, a hlavně má **číselné** terminální metody. Získáš ho z `mapToInt`, `IntStream.range...`, `text.chars()` nebo `Arrays.stream(int[])`.

| Metoda | Vrací | Co dělá | Příklad | Výsledek |
|---|---|---|---|---|
| `sum()` | `int` | součet | `IntStream.rangeClosed(1, 4).sum()` | `10` |
| `average()` | `OptionalDouble` | průměr (prázdný → `empty`) | `IntStream.rangeClosed(10, 20).average().orElse(0)` | `15.0` |
| `min()` / `max()` | `OptionalInt` | nejmenší / největší | `IntStream.of(4, 9, 2).max().getAsInt()` | `9` |
| `count()` | `long` | počet | `IntStream.range(0, 7).count()` | `7` |
| `summaryStatistics()` | `IntSummaryStatistics` | počet, součet, min, průměr, max najednou | `IntStream.of(4, 9, 2).summaryStatistics()` | min 2, max 9, součet 15 |
| `boxed()` | `Stream<Integer>` | zpět na objekty | `IntStream.of(1, 2).boxed().toList()` | `[1, 2]` |
| `mapToObj(f)` | `Stream<R>` | převod čísel na objekty | `IntStream.rangeClosed(1, 3).mapToObj(i -> "x" + i).toList()` | `[x1, x2, x3]` |
| `filter`, `map`, `limit`, `sorted`... | `IntStream` | stejné jako u `Stream`, ale s `int` | `IntStream.rangeClosed(10, 20).filter(n -> n % 3 == 0).boxed().toList()` | `[12, 15, 18]` |

`average()` vrací **`OptionalDouble`**: použij `.orElse(0)` (na prázdném streamu nemá co spočítat), nebo `getAsDouble()`.

---

## 6. Collectors (`collect`)

`stream.collect(Collectors.xyz(...))` sestaví výsledek. Potřebuješ `import java.util.stream.Collectors;`.

| Collector | Co vytvoří | Příklad | Výsledek |
|---|---|---|---|
| `toList()` | `List` (měnitelný; `.toList()` je nemodifikovatelný) | `names.stream().collect(Collectors.toList())` | `[Anna, Petr, Karel, Adam, Eva]` |
| `toSet()` | `Set` (bez duplicit, pořadí není zaručené) | `nums.stream().collect(Collectors.toSet()).size()` | `4` |
| `joining(oddělovač)` | jeden `String` (jen z textů) | `names.stream().collect(Collectors.joining(", "))` | `Anna, Petr, Karel, Adam, Eva` |
| `joining(odd., předpona, přípona)` | `String` s ohraničením | `Stream.of("a","b").collect(Collectors.joining(", ", "[", "]"))` | `[a, b]` |
| `counting()` | počet (`Long`) | `names.stream().collect(Collectors.counting())` | `5` |
| `averagingInt(f)` | průměr (`Double`) | `names.stream().collect(Collectors.averagingInt(String::length))` | `4.0` |
| `summingInt(f)` | součet (`Integer`) | `names.stream().collect(Collectors.summingInt(String::length))` | `20` |
| `toMap(klíč, hodnota)` | `Map`; **duplicitní klíč = výjimka** | `names.stream().collect(Collectors.toMap(n -> n, String::length))` | mapa jméno → délka |
| `toMap(klíč, hodnota, sloučení)` | `Map` se sloučením duplicit | `...toMap(n -> n.length(), n -> n, (a, b) -> a + "," + b)` | `{3=Eva, 4=Anna,Petr,Adam, 5=Karel}` |
| `groupingBy(klíč)` | `Map<K, List<T>>` – seskupení | `names.stream().collect(Collectors.groupingBy(String::length))` | `{3=[Eva], 4=[Anna, Petr, Adam], 5=[Karel]}` |
| `groupingBy(klíč, downstream)` | seskupení + další collector na každou skupinu | `...groupingBy(String::length, Collectors.counting())` | `{3=1, 4=3, 5=1}` |
| `mapping(f, downstream)` | převede prvky ve skupině (používá se uvnitř `groupingBy`) | `...groupingBy(String::length, Collectors.mapping(n -> n.substring(0, 1), Collectors.toList()))` | `{3=[E], 4=[A, P, A], 5=[K]}` |
| `partitioningBy(p)` | `Map<Boolean, List<T>>` – dvě skupiny | `names.stream().collect(Collectors.partitioningBy(n -> n.length() > 3))` | `{false=[Eva], true=[Anna, Petr, Karel, Adam]}` |

Vzor z opáčka (jméno → seznam čísel):
```java
entries.stream().collect(Collectors.groupingBy(
        x -> x.split(":")[0],                                           // klíč
        Collectors.mapping(x -> x.split(":")[1], Collectors.toList())));// hodnota
```
`groupingBy` standardně vrací `HashMap` (pořadí klíčů není zaručené); `groupingBy(klíč, TreeMap::new, downstream)` je seřadí, `LinkedHashMap::new` zachová pořadí prvního výskytu.

---

## 7. Optional

`Optional<T>` je obal na hodnotu, která **může chybět**. Vrací ho `findFirst`, `findAny`, `min`, `max`, `reduce(op)`. Číselné varianty: `OptionalInt`, `OptionalDouble`.

| Metoda | Co dělá | Příklad | Výsledek |
|---|---|---|---|
| `Optional.of(x)` | obal s hodnotou (`x` nesmí být `null`) | `Optional.of("Ahoj")` | `Optional[Ahoj]` |
| `Optional.empty()` | prázdný obal | `Optional.empty()` | `Optional.empty` |
| `Optional.ofNullable(x)` | `null` → prázdný, jinak s hodnotou | `Optional.ofNullable(null)` | `Optional.empty` |
| `isPresent()` / `isEmpty()` | je / není hodnota | `Optional.of(1).isPresent()` | `true` |
| `get()` | hodnota, nebo výjimka `NoSuchElementException` (raději nepoužívej) | `Optional.of(1).get()` | `1` |
| `orElse(náhrada)` | hodnota, nebo náhrada | `Optional.empty().orElse("nic")` | `nic` |
| `orElseGet(supplier)` | hodnota, nebo vypočtená náhrada | `Optional.empty().orElseGet(() -> "nic")` | `nic` |
| `orElseThrow()` | hodnota, nebo výjimka | `Optional.of(5).orElseThrow()` | `5` |
| `ifPresent(akce)` | akce jen pokud hodnota existuje | `Optional.of("Honza").ifPresent(n -> System.out.println("Jmeno: " + n))` | `Jmeno: Honza` |
| `ifPresentOrElse(akce, jinak)` | akce pro obě možnosti | `opt.ifPresentOrElse(x -> System.out.println(x * 2), () -> System.out.println("nenalezeno"))` | `20` nebo `nenalezeno` |
| `map(f)` | převede hodnotu (prázdný zůstane prázdný) | `Optional.of("Honza").map(String::toUpperCase)` | `Optional[HONZA]` |
| `filter(p)` | ponechá hodnotu, jen když splní podmínku | `Optional.of(10).filter(x -> x > 50)` | `Optional.empty` |
| `or(supplier)` | náhradní Optional, když je prázdný | `Optional.empty().or(() -> Optional.of(1))` | `Optional[1]` |

Pozor: `System.out.println(optional)` vypíše `Optional[10]`, ne `10`. Hodnotu získáš přes `orElse`, `ifPresent`, `get`.

`OptionalDouble` (z `average()`): `getAsDouble()`, `orElse(0)`, `isPresent()`, `ifPresent(...)`.

---

## 8. Comparator

Pravidlo, jak porovnat dva prvky (`(a, b) -> int`: záporné = a před b, 0 = shoda, kladné = a za b). Používá se v `sorted`, `min`, `max`.

| Metoda | Co dělá | Příklad | Výsledek |
|---|---|---|---|
| `Comparator.naturalOrder()` | přirozené řazení | `nums.stream().sorted(Comparator.naturalOrder()).toList()` | `[1, 3, 3, 5, 8]` |
| `Comparator.reverseOrder()` | opačné přirozené řazení | `nums.stream().sorted(Comparator.reverseOrder()).toList()` | `[8, 5, 3, 3, 1]` |
| `Comparator.comparing(klíč)` | řazení podle klíče vytaženého z prvku | `names.stream().sorted(Comparator.comparing(n -> n.charAt(n.length() - 1))).toList()` | `[Anna, Eva, Karel, Adam, Petr]` |
| `Comparator.comparingInt(klíč)` | totéž pro `int` klíč (bez obalování) | `names.stream().sorted(Comparator.comparingInt(String::length)).toList()` | `[Eva, Anna, Petr, Adam, Karel]` |
| `.reversed()` | otočí pořadí | `Comparator.comparingInt(String::length).reversed()` | od nejdelšího |
| `.thenComparing(klíč)` | druhé kritérium při shodě prvního | `Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder())` | délka, pak abeceda |
| `Integer.compare(a, b)` | porovnání dvou `int` v lambdě | `(a, b) -> Integer.compare(b, a)` | sestupně |
| `Comparator.nullsFirst(c)` / `nullsLast(c)` | řazení s `null` hodnotami | | |

Pravidlo pro ruční lambdu: **vzestupně** `compare(a, b)`, **sestupně** `compare(b, a)`.
V `comparing(s -> ...)` lambda vrací **klíč** (např. znak), ne -1/0/1.

---

## 9. Rychlá orientace: co použít kdy

| Chci... | Použij |
|---|---|
| vybrat prvky podle podmínky | `filter` |
| změnit každý prvek (nebo jeho typ) | `map` |
| vypsat prvky | `forEach(System.out::println)` |
| vyrobit nový seznam | `.toList()` (nebo `collect(Collectors.toList())`) |
| spočítat prvky | `count()` (výsledek `long`) |
| součet / průměr / min / max čísel | `mapToInt(...)` a pak `sum()` / `average()` / `min()` / `max()` |
| zjistit, zda nějaký / všechny / žádný prvek splňuje podmínku | `anyMatch` / `allMatch` / `noneMatch` |
| najít první prvek podle podmínky | `filter(...).findFirst()` (výsledek `Optional`) |
| jen prvních n / přeskočit n | `limit(n)` / `skip(n)` |
| odstranit duplicity | `distinct()` |
| seřadit | `sorted()` / `sorted(Comparator...)` |
| spojit texty do jednoho | `collect(Collectors.joining(", "))` |
| seskupit do mapy | `collect(Collectors.groupingBy(...))` |
| rozdělit na dvě skupiny | `collect(Collectors.partitioningBy(...))` |
| řešit "hodnota možná není" | `Optional`: `orElse`, `ifPresent`, `ifPresentOrElse` |
| čísla od a do b | `IntStream.range(a, b)` / `rangeClosed(a, b)` |
