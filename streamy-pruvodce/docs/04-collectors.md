# Díl 4 – Collectors (`collect`)

> Kód: [`Lekce04`](../src/main/java/streamy/dil04/Lekce04.java)
> Spuštění: `java -cp target/classes streamy.dil04.Lekce04 <klíč>` (klíče: `toList`, `toSet`, `joining`, `groupingBy`, `mapping`, `counting`, `partitioningBy`, `toMap`)

`collect(...)` je terminální operace, která z prvků streamu **sestaví výsledek** (seznam, mapu, text). Co sestaví, určuje **Collector** z třídy `Collectors`.

Vstup ukázek: `List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321")`.

| Collector | Výsledek | Ukázka |
|---|---|---|
| `toList()` | `List` (starší zápis; dnes stačí `.toList()`) | `[Anna, Petr, Karel, Anna]` |
| `toSet()` | `Set` bez duplicit (pořadí není zaručené) | 3 prvky |
| `joining(", ")` | jeden `String` | `Anna, Petr, Karel, Anna` |
| `groupingBy(klíč)` | `Map<K, List<T>>` | skupiny podle jména |
| `groupingBy(klíč, mapping(co, toList()))` | `Map<K, List<jiné>>` | jméno → čísla |
| `groupingBy(klíč, counting())` | `Map<K, Long>` | kolikrát se klíč vyskytl |
| `partitioningBy(podmínka)` | `Map<Boolean, List<T>>` | `{false=[3, 5], true=[2, 4]}` |
| `toMap(klíč, hodnota)` | `Map<K, V>` | při duplicitním klíči **výjimka**, pokud nedáš sloučení |

## Úloha 3b – jméno → seznam čísel (nejdůležitější vzor)
```java
Map<String, List<String>> telefony = entries.stream()
        .collect(Collectors.groupingBy(
                x -> x.split(":")[0],                                          // KLÍČ: jméno
                Collectors.mapping(x -> x.split(":")[1], Collectors.toList())  // HODNOTA: čísla
        ));
```
Výsledek: `{Anna=[1234, 4321], Petr=[6789], Karel=[1357]}`.

Bez `mapping` by v seznamu zůstaly celé záznamy (`Anna:1234`). `mapping` říká: "do skupiny ulož jen tohle".

## Pořadí v mapě
`groupingBy` standardně vrací `HashMap` – **pořadí klíčů není zaručené**. Chceš-li pořadí podle prvního výskytu,
dej mapě `LinkedHashMap::new` jako prostřední argument (viz [`Opacko.cislaPodleJmena`](../src/main/java/streamy/opacko/Opacko.java)):
```java
Collectors.groupingBy(klic, LinkedHashMap::new, Collectors.mapping(hodnota, Collectors.toList()))
```
V testu pořadí klíčů obvykle nikdo nehodnotí, ale výpis pak může vypadat jinak než u spolužáka – není to chyba.

## toMap a duplicitní klíč
```java
toMap(z -> jmeno(z), z -> cislo(z))                       // "Anna" dvakrát -> IllegalStateException: Duplicate key
toMap(z -> jmeno(z), z -> cislo(z), (a, b) -> a + "," + b) // třetí argument sloučí: Anna=1234,4321
```
Proto se na seznam čísel k jednomu jménu hodí `groupingBy`, ne `toMap`.

## Co si zapamatovat
* `groupingBy` = seskupit, `mapping` = co do skupiny uložit, `counting` = spočítat skupinu,
* `joining` jen pro stringy,
* `toMap` neumí duplicitní klíče bez sloučení,
* `Collectors.toList()` = `collect`, kratší `.toList()` je přímo na streamu.
