package streamy.opacko;

/**
 * Úloha 5: kniha s názvem a počtem stran.
 *
 * <p>Atributy jsou {@code private} a přístup je přes gettery (správný objektový zápis).
 * V testu pak v streamu píšeš {@code Book::getPages} místo {@code x -> x.pages}.</p>
 */
public class Book {

    private final String title;
    private final int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return title + " (" + pages + " s.)";
    }
}
