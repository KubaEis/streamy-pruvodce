# Díl 1 – Základy streamů

> Kód: [`Lekce01`](../src/main/java/streamy/dil01/Lekce01.java)
> Spuštění: `java -cp target/classes streamy.dil01.Lekce01 <klíč>` (klíče: `cyklus`, `zdroje`, `pipeline`, `linost`, `jedenStream`, `nemeniZdroj`)

## 1. Co je stream

**Stream** je posloupnost prvků, kterou zpracováváš řetězem operací (**pipeline**). Neukládá data, jen je "protéká".
Místo cyklu popisuješ **co chceš** (vyfiltruj, převeď, spočítej), ne **jak** to krok po kroku udělat.

```java
int soucet = cisla.stream()          // 1) ZDROJ
        .filter(c -> c % 2 == 0)     // 2) MEZILEHLÁ operace (vrací Stream)
        .mapToInt(c -> c)            //    další mezilehlá
        .sum();                      // 3) TERMINÁLNÍ operace (vrátí výsledek, spustí výpočet)
```

Stejný úkol cyklem: `for (...) { if (...) soucet += c; }`. Klíč `cyklus` → `12`, `12`.

## 2. Tři části každé pipeline

| Část | Co dělá | Příklady |
|---|---|---|
| **Zdroj** | vyrobí stream | `list.stream()`, `Arrays.stream(pole)`, `Stream.of(...)`, `IntStream.rangeClosed(1, 5)` |
| **Mezilehlé operace** | vrací **nový stream**, dají se řetězit | `filter`, `map`, `sorted`, `distinct`, `limit` |
| **Terminální operace** | **ukončí** pipeline a vrátí výsledek / udělá akci | `forEach`, `count`, `sum`, `collect`, `toList`, `findFirst` |

Klíč `zdroje` → `3 3 3 5`. Klíč `pipeline` → `[16, 36]`.

## 3. Líné vyhodnocení

Mezilehlé operace se **neprovedou**, dokud nepřijde terminální operace. Teprve ta celé potrubí "pustí".

Klíč `linost`:
```
pipeline sestavena, zatím nic neběželo
zpracovávám 1
zpracovávám 2
zpracovávám 3
```
Prvky putují potrubím **po jednom** (prvek 1 projde celou pipeline, pak 2...), ne "nejdřív všechno filter, pak všechno map".

## 4. Stream lze použít jen jednou

Po terminální operaci je stream "spotřebovaný". Druhé použití vyhodí `IllegalStateException`
(*stream has already been operated upon or closed*). Klíč `jedenStream`. Chceš-li výsledek znovu, vytvoř stream znovu ze zdroje.

## 5. Stream nemění zdroj

`zdroj.stream().filter(...).toList()` vytvoří **nový** seznam, původní zůstane. Klíč `nemeniZdroj` → `[1, 2, 3, 4]` a `[2, 4]`.
(Naopak `list.removeIf(...)` původní seznam mění.)

## Co si zapamatovat
* zdroj → mezilehlé → **terminální** (bez terminální se nic nestane),
* mezilehlé vrací Stream, terminální vrací výsledek (číslo, seznam, Optional, nic),
* jeden stream = jedno použití, zdroj se nemění,
* v testu "využívej co nejvíce Stream API a funkcionální styl" = píšeš pipeline, ne cykly.
