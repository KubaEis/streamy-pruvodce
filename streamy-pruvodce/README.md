# Streamy průvodce

Studijní Java projekt – **praktický návod na Stream API** (JDK 25) a kompletní vyřešené **"Opáčko na test"**.
Postavený podle stejného vzoru jako *Lambda průvodce*: každý díl má kapitolu v `docs/`, spustitelnou lekci v kódu
a očekávané výstupy. Vše česky.

> **Cíl:** před testem projít látku, **spustit** ukázky, vidět očekávané výstupy a nakonec si zkusit úlohy napsat sám.

## Obsah

| Díl | Téma | Kapitola | Kód |
|---|---|---|---|
| 1 | Základy: zdroj, pipeline, terminální operace, líné vyhodnocení | [docs/01](docs/01-zaklady-streamu.md) | `streamy.dil01.Lekce01` |
| 2 | Mezilehlé operace: `filter`, `map`, `distinct`, `sorted`, `limit`, `flatMap` | [docs/02](docs/02-mezilehle-operace.md) | `streamy.dil02.Lekce02` |
| 3 | Terminální operace: `forEach`, `count`, `sum`, `average`, `reduce`, `match`, `find` | [docs/03](docs/03-terminalni-operace.md) | `streamy.dil03.Lekce03` |
| 4 | Collectors: `groupingBy`, `mapping`, `counting`, `joining`, `toMap` | [docs/04](docs/04-collectors.md) | `streamy.dil04.Lekce04` |
| 5 | `Optional` | [docs/05](docs/05-optional.md) | `streamy.dil05.Lekce05` |
| 6 | Řazení a `Comparator` | [docs/06](docs/06-razeni-a-comparator.md) | `streamy.dil06.Lekce06` |
| – | **Opáčko na test** (6 úloh krok za krokem) | [docs/07](docs/07-opacko-na-test.md) | `streamy.opacko.Opacko` |
| – | **Úkoly z prezentace 1. Streamy** (úkoly 1-6b + závěrečný) | [docs/08](docs/08-prezentace-ukoly.md) | `streamy.prezentace.Prezentace` |

Dále: [Přehled všech metod Stream API](README_METODY_STREAM.md) · [Studijní plán na večer před testem](docs/studijni-plan.md) · [Taháček](docs/tahak.md) · [Slovníček pojmů](docs/slovnicek-pojmu.md).

## Struktura

```text
streamy-pruvodce/
├── pom.xml                      Maven, JDK 25, JUnit 5
├── docs/                        kapitoly 01-08, taháček, slovníček, studijní plán
└── src/
    ├── main/java/streamy/
    │   ├── spolecne/Spoustec.java     spouštění jednotlivých ukázek
    │   ├── dil01 ... dil06/           Lekce01 až Lekce06
    │   ├── opacko/                    Opacko (úlohy 1-6) a Book
    │   └── prezentace/                Prezentace (úkoly ze slajdů) a Person
    └── test/java/streamy/   OpackoTest, PrezentaceTest, TestPomucky
```

## Spuštění

Každá lekce se spouští třídou s `main`. **Bez argumentu vypíše jen nabídku ukázek**, s klíčem spustí konkrétní ukázku, s `vse` všechny.

### V IntelliJ IDEA
1. **File → Open…** a vyber složku `streamy-pruvodce` (nebo `pom.xml` → *Open as Project*).
2. Nastav JDK 25 (**File → Project Structure → Project → SDK**).
3. Otevři např. `Opacko.java`, zelená šipka u `main` → *Run*. Klíč zadáš v **Run → Edit Configurations → Program arguments** (např. `1` nebo `1 2 3` nebo `vse`).

### Z příkazové řádky
```bash
mvn clean package                                          # přeloží + testy
java -cp target/classes streamy.opacko.Opacko vse          # celé opáčko
java -cp target/classes streamy.opacko.Opacko 3            # jen úloha 3
java -cp target/classes streamy.dil04.Lekce04 mapping      # jedna ukázka
```
Bez Mavenu stačí: `javac -encoding UTF-8 -d target/classes $(find src/main -name "*.java")`
(při špatné diakritice v konzoli přidej `-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8`).

## Testy
```bash
mvn test
```
`OpackoTest` a `PrezentaceTest` porovnávají výpis každé úlohy s očekávaným výstupem (řádek po řádku).

## Jak to použít zítra před testem
1. [Studijní plán](docs/studijni-plan.md) – pořadí a časy.
2. U každého dílu spusť lekci a porovnej výstup s kapitolou.
3. Opáčko si napiš sám a porovnej s [`Opacko.java`](src/main/java/streamy/opacko/Opacko.java).
4. Ráno si projdi [taháček](docs/tahak.md).

## Poznámky k původnímu projektu StreamyOpackonaTest
Původní řešení fungovalo, tady je ale upraveno a vysvětleno:
* `Main.java` byl jen šablona IntelliJ (nic z úloh) → nahrazen třídou `Opacko` se spouštěčem po úlohách,
* styl kódu sjednocen s prezentacemi (krátké lambdy, jeden krok streamu na řádek, `System.out::println`, žádné pomocné metody),
* výpis má popisky `Úloha 1a:`, `Úloha 1b:`... (zadání požaduje přehledný výpis),
* `Book` má `private` atributy a gettery stejně jako `Person` v prezentaci,
* u úlohy 3b je `LinkedHashMap`, takže pořadí jmen ve výpisu je stabilní,
* doplněny úkoly z prezentace (třída `Prezentace`), kapitoly, taháček a testy.
