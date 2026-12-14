package streamy.opacko;

// Úloha 5: kniha s názvem a počtem stran (stejný tvar jako třída Person v prezentaci)
public class Book {
    private String title;
    private int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() { return title; }
    public int getPages() { return pages; }
}
