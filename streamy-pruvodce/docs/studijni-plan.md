# Studijní plán – příprava na zítřejší test

Celé to jde zvládnout za **cca 2,5 až 3 hodiny**. Nejdůležitější je poslední krok: napsat si řešení sám a porovnat.

| # | Co | Čas | Jak |
|---|---|---|---|
| 1 | [Díl 1 – základy](01-zaklady-streamu.md) | 15 min | přečíst, spustit `Lekce01 vse` |
| 2 | [Díl 2 – filter, map, ...](02-mezilehle-operace.md) | 25 min | spustit `Lekce02 vse`, u každé operace si vyzkoušet vlastní podmínku |
| 3 | [Díl 3 – terminální operace](03-terminalni-operace.md) | 25 min | hlavně `average` a `orElse`, `findFirst` |
| 4 | [Díl 4 – Collectors](04-collectors.md) | 30 min | `groupingBy` + `mapping` napsat zpaměti 3x |
| 5 | [Díl 5 – Optional](05-optional.md) | 15 min | `ifPresentOrElse` |
| 6 | [Díl 6 – řazení](06-razeni-a-comparator.md) | 20 min | `comparing`, `reversed`, `charAt` |
| 7 | [Opáčko krok za krokem](07-opacko-na-test.md) | 45 min | přečíst úlohu, **zavřít řešení, napsat si ji sám**, porovnat s `Opacko.java` |
| 8 | [Úkoly z prezentace](08-prezentace-ukoly.md) | 20 min | spustit `Prezentace vse`, závěrečný úkol (`Person`) zkusit napsat sám |
| 9 | [Taháček](tahak.md) | 10 min | prohlédnout večer a ráno před testem |

## Samostatný nácvik (nejdůležitější)
1. Založ si prázdnou třídu a z PDF zadání napiš všech 6 úloh **bez nahlížení**. Všechny výpisy označ `Úloha 1a:`, `Úloha 1b:`...
2. Porovnej výstupy s `java -cp target/classes streamy.opacko.Opacko vse`.
3. Co jsi nevěděl, najdi v tabulce níže.

| Nevím jak... | Otevři |
|---|---|
| vybrat prvky podle podmínky | [02](02-mezilehle-operace.md) `filter` |
| spočítat průměr / součet | [03](03-terminalni-operace.md) |
| vyrobit seznam z jiného seznamu | [02](02-mezilehle-operace.md) `map` |
| dostat mapu jméno → čísla | [04](04-collectors.md) |
| pracovat s `Optional` | [05](05-optional.md) |
| řadit objekty / řadit podle něčeho zvláštního | [06](06-razeni-a-comparator.md) |

## Tipy na test
* Čti zadání slovo po slovu: **"více než"** = `>`, **"alespoň"** = `>=`, **"kratší než"** = `<`.
* Nejdřív zadání dokonči funkčně, až potom ladit formát výpisu. Ale **popisky úloh nezapomeň**, hodnotí se přehlednost.
* Nevíš-li přesný název metody, napiš za tečku v IntelliJ `Ctrl+Space` – nabídne `filter`, `map`, `sorted`...
* Když něco nejde přeložit: zkontroluj `import java.util.*;` a `import java.util.stream.*;`.
