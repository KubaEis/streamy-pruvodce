# Slovníček pojmů

| Pojem | Vysvětlení | Kde |
|---|---|---|
| **Stream** | posloupnost prvků zpracovávaná pipeline; nemá vlastní úložiště | [01](01-zaklady-streamu.md) |
| **Pipeline** | zdroj + mezilehlé operace + terminální operace | [01](01-zaklady-streamu.md) |
| **Mezilehlá operace** | vrací stream, je líná (`filter`, `map`, `sorted`...) | [02](02-mezilehle-operace.md) |
| **Terminální operace** | ukončí stream, vrátí výsledek, spustí výpočet (`count`, `collect`...) | [03](03-terminalni-operace.md) |
| **Líné vyhodnocení** | mezilehlé operace se provedou až s terminální | [01](01-zaklady-streamu.md) |
| **`filter`** | ponechá prvky splňující podmínku (`Predicate`) | [02](02-mezilehle-operace.md) |
| **`map`** | převede každý prvek funkcí (`Function`) | [02](02-mezilehle-operace.md) |
| **`flatMap`** | převede každý prvek na stream a všechny spojí | [02](02-mezilehle-operace.md) |
| **`IntStream`** | stream primitivních `int`; má `sum`, `average`, `min`, `max` | [03](03-terminalni-operace.md) |
| **`mapToInt`** | převod `Stream<T>` na `IntStream` | [02](02-mezilehle-operace.md) |
| **`reduce`** | složí prvky do jedné hodnoty | [03](03-terminalni-operace.md) |
| **`Collector` / `Collectors`** | předpis, jak sestavit výsledek v `collect` | [04](04-collectors.md) |
| **`groupingBy`** | seskupí prvky do mapy podle klíče | [04](04-collectors.md) |
| **`mapping`** | downstream collector: převede prvky ve skupině | [04](04-collectors.md) |
| **`partitioningBy`** | rozdělí na `true` a `false` skupinu | [04](04-collectors.md) |
| **`Optional<T>`** | obálka na hodnotu, která může chybět | [05](05-optional.md) |
| **`OptionalDouble`** | totéž pro `double` (vrací ho `average`) | [03](03-terminalni-operace.md) |
| **`ifPresentOrElse`** | akce pro případ, že hodnota je / není | [05](05-optional.md) |
| **`Comparator`** | pravidlo porovnání dvou prvků | [06](06-razeni-a-comparator.md) |
| **`Comparator.comparing`** | comparator podle klíče vytaženého z prvku | [06](06-razeni-a-comparator.md) |
| **Stabilní řazení** | shodné prvky zůstanou v původním pořadí | [06](06-razeni-a-comparator.md) |
| **Reference na metodu** | zkrácená lambda, např. `String::length` | [tahak](tahak.md) |
| **Vedlejší účinek** | změna stavu mimo funkci (např. výpis); `forEach` ho dělá záměrně | [01](01-zaklady-streamu.md) |
