# Díl 6 – Řazení a Comparator

> Kód: [`Lekce06`](../src/main/java/streamy/dil06/Lekce06.java)
> Spuštění: `java -cp target/classes streamy.dil06.Lekce06 <klíč>` (klíče: `prirozene`, `sestupne`, `comparing`, `reversed`, `thenComparing`, `lambda`, `posledniPismeno`)

`sorted()` seřadí stream. Bez argumentu používá **přirozené řazení** (čísla vzestupně, texty abecedně).
S argumentem dostane **Comparator** = pravidlo, jak porovnat dva prvky.

## Nejčastější zápisy

| Chci řadit | Zápis |
|---|---|
| přirozeně | `.sorted()` |
| sestupně (čísla, texty) | `.sorted(Comparator.reverseOrder())` |
| podle vlastnosti objektu | `.sorted(Comparator.comparing(Book::getPages))` |
| podle vlastnosti **sestupně** | `.sorted(Comparator.comparing(Book::getPages).reversed())` |
| podle dvou kritérií | `.sorted(Comparator.comparing(A::x).thenComparing(A::y))` |
| ručně lambdou | `.sorted((a, b) -> Integer.compare(b.getPages(), a.getPages()))` |

## Lambda Comparator
`(a, b) -> Integer.compare(a, b)` vrací záporné číslo (a před b), 0 (shoda), kladné (a za b).
**Vzestupně** = `compare(a, b)`, **sestupně** = `compare(b, a)` (prohozené argumenty). Neodčítej (`a - b` může přetéct).

## Úloha 5a – názvy knih > 200 stran, sestupně podle stran
```java
books.stream()
     .filter(b -> b.getPages() > 200)                          // Java základy 300, Algoritmy 450, Testování 220
     .sorted(Comparator.comparing(Book::getPages).reversed())  // 450, 300, 220
     .map(Book::getTitle)                                      // jen názvy
     .forEach(System.out::println);                            // Algoritmy, Java základy, Testování
```
**Pořadí operací**: nejdřív `sorted` (potřebuješ knihy s `pages`), až potom `map` na názvy. Po `map(Book::getTitle)`
už stream obsahuje jen texty a podle stran se řadit nedá.

## Úloha 6 – řazení podle posledního písmene
```java
names.stream()
     .sorted(Comparator.comparing(n -> n.charAt(n.length() - 1)))
     .toList();
```
`n.charAt(n.length() - 1)` = poslední znak. Poslední písmena: Eva→a, Adam→m, Tereza→a, Radim→m, Jan→n, Marek→k.
Řazení a, a, k, m, m, n → **`[Eva, Tereza, Marek, Adam, Radim, Jan]`**.
`sorted` je **stabilní**: Eva a Tereza (obě `a`) zůstanou v původním pořadí, stejně Adam a Radim (obě `m`).

## Co si zapamatovat
* `Comparator.comparing(zdroj klíče)` je nejčistší zápis; `.reversed()` otočí pořadí,
* sestupně u čísel v lambdě: prohoď `a` a `b`,
* v `comparing(n -> ...)` lambda vrací **klíč** (např. znak), ne číslo -1/0/1.
