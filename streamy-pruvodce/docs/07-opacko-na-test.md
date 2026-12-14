# Opáčko na test – řešení krok za krokem

> Zadání: PDF "Opáčko na test – Java Stream API" (6 úloh)
> Kód: [`Opacko`](../src/main/java/streamy/opacko/Opacko.java), [`Book`](../src/main/java/streamy/opacko/Book.java) · testy: [`OpackoTest`](../src/test/java/streamy/opacko/OpackoTest.java)
> Spuštění: `java -cp target/classes streamy.opacko.Opacko <klíč>` (klíče `1` až `6`, nebo `vse`)

**Pokyny ze zadání (hodnotí se!)**
1. Kód přehledný, klíčové části komentované, **jasně poznat, která část řeší kterou úlohu**.
2. **Výpis přehledný**, jasně poznat, ke které úloze patří (proto `===== Úloha 1: ... =====` a `1a)`, `1b)`...).
3. Co nejvíce **Stream API** a funkcionální styl (žádné ruční cykly na zpracování dat).

Tip: začni každou úlohu komentářem `// ===== Úloha 3 =====` a každý výpis předřaď `"3a) "`.

---

## Úloha 1 – Hodnocení testu
`List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);`

**(a) výsledky > 90** – `filter` + `forEach`:
```java
results.stream().filter(x -> x > 90).forEach(System.out::println);   // 92, 100
```
**(b) průměr** – `mapToInt` → `average` → `orElse`:
```java
double average = results.stream().mapToInt(Integer::intValue).average().orElse(0);   // 68.625
```
**(c) slovní hodnocení** – `map` s podmínkami, formát `hodnocení - body`:
```java
List<String> grades = results.stream().map(x -> {
    if (x < 50) return "nedostatečně - " + x;
    if (x < 65) return "dostatečně - " + x;
    if (x < 80) return "dobře - " + x;
    if (x < 90) return "chvalitebně - " + x;
    return "výborně - " + x;                        // 90 a víc
}).toList();
```
Výstup: `nedostatečně - 45, dobře - 78, výborně - 92, dostatečně - 60, nedostatečně - 30, chvalitebně - 89, výborně - 100, dostatečně - 55`.

Pasti: (a) je **více než 90** (`> 90`), ale ve (c) je "výborně" od 90 včetně (jinak ne, protože 90 není `< 90`). Hranice: 50 → dostatečně, 65 → dobře, 80 → chvalitebně, 90 → výborně.
Kód v projektu je psaný stejně jako na slajdech: všechno v jedné metodě `uloha1()`, lambda s blokovým tělem a `return` na každé cestě.

---

## Úloha 2 – Textová transformace
`String text = "Stream API v jazyce Java je mocný nástroj.";`
```java
String[] words = text.split(" ");       // [Stream, API, v, jazyce, Java, je, mocný, nástroj.]
```
**(a) slova s délkou >= 5**
```java
Arrays.stream(words).filter(x -> x.length() >= 5).forEach(System.out::println);
// Stream, jazyce, mocný, nástroj.
```
**(b) seznam délek**
```java
List<Integer> lengths = Arrays.stream(words).map(String::length).toList();   // [6, 3, 1, 6, 4, 2, 5, 8]
```
**(c) velká písmena, bez slov kratších než 4**
```java
List<String> upper = Arrays.stream(words)
        .filter(x -> x.length() >= 4)      // "kratší než 4" = vyhoď < 4, ponech >= 4
        .map(String::toUpperCase)
        .toList();                          // [STREAM, JAZYCE, JAVA, MOCNÝ, NÁSTROJ.]
```
Pasti: `"nástroj."` má **tečku**, délka je 8. Chceš-li slova bez interpunkce: `text.split("[ .]+")` nebo `replace(".", "")` před splitem –
v zadání to není požadováno, dej to jako poznámku, pokud to řešíš. "alespoň 5" = `>= 5`, "kratší než 4" = `< 4` (ponech `>= 4`).

---

## Úloha 3 – Telefonní seznam
`List<String> entries = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");`

**(a) unikátní jména**
```java
List<String> names = entries.stream().map(x -> x.split(":")[0]).distinct().toList();   // [Anna, Petr, Karel]
```
**(b) mapa jméno → seznam čísel**
```java
Map<String, List<String>> phones = entries.stream().collect(Collectors.groupingBy(
        x -> x.split(":")[0],                                           // klíč
        Collectors.mapping(x -> x.split(":")[1], Collectors.toList())   // hodnota
));   // {Anna=[1234, 4321], Petr=[6789], Karel=[1357]} (pořadí klíčů u HashMap nemusí být stejné)
```
**(c) počet různých lidí**
```java
long count = entries.stream().map(x -> x.split(":")[0]).distinct().count();   // 3
```
Pasti: `x.split(":")[0]` = jméno, `[1]` = číslo. `count()` je `long`. Bez `mapping` by v mapě zůstaly celé záznamy.

---

## Úloha 4 – Optional
`List<Integer> numbers = List.of(7, 2, 9, 4, 10, 3);`
```java
// (a)
Optional<Integer> number = numbers.stream().filter(x -> x % 2 == 0 && x > 5).findFirst();   // Optional[10]
// (b)
number.ifPresentOrElse(x -> System.out.println(x * 2), () -> System.out.println("nenalezeno"));   // 20
```
Detaily viz [díl 5](05-optional.md).

---

## Úloha 5 – Knihy
Třída s **atributy `title` a `pages`**, konstruktorem a gettery (stejný tvar jako `Person` v prezentaci):
```java
public class Book {
    private final String title;
    private final int pages;
    Book(String title, int pages) { this.title = title; this.pages = pages; }
    String getTitle() { return title; }
    int getPages() { return pages; }
}
```
(Jednodušší varianta bez getterů: pole bez `private` a přístup `x.pages`, funguje ve stejném balíčku. Getter je čistší.
Ještě kratší: `record Book(String title, int pages) {}` – ale zadání říká "třída s atributy", drž se klasické třídy.)

**(a) názvy knih > 200 stran, sestupně podle stran**
```java
books.stream()
     .filter(b -> b.getPages() > 200)
     .sorted(Comparator.comparingInt(Book::getPages).reversed())
     .map(Book::getTitle)
     .forEach(System.out::println);   // Algoritmy, Java základy, Testování
```
**(b) průměr stran**
```java
double avg = books.stream().mapToInt(Book::getPages).average().orElse(0);   // (300+180+450+220)/4 = 287.5
```
Pasti: `sorted` **před** `map` na názvy. "více než 200" = `> 200` (Stream API má 180, vypadne).

---

## Úloha 6 – Bonus: jména podle posledního písmene
```java
List<String> sorted = names.stream()
        .sorted(Comparator.comparing(x -> x.charAt(x.length() - 1)))
        .toList();
// [Eva, Tereza, Marek, Adam, Radim, Jan]
```
Postup: poslední písmena `a, m, a, m, n, k` → seřazeno `a a k m m n`, shody zůstanou v původním pořadí (stabilní `sorted`).

---

## Kontrolní seznam před odevzdáním
- [ ] každá úloha má vlastní komentář a nadpis ve výpisu (`Úloha 1a:` ...),
- [ ] žádné `for` cykly na zpracování dat (jen případně `forEach`),
- [ ] import `java.util.*` a `java.util.stream.*` (kvůli `Collectors`),
- [ ] `findFirst`/`average` ošetřené (`orElse`, `ifPresentOrElse`),
- [ ] správné hranice (`>`, `>=`, `<`) podle slov v zadání,
- [ ] třída `Book` má `title` a `pages` a konstruktor `Book(String, int)`.
