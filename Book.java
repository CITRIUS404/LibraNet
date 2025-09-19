public class Book extends LibraryItem {
    private int pageCount;

    public Book(String title, int pageCount) {
        super(title);
        this.pageCount = pageCount;
    }

    public int getPageCount() {
        return pageCount;
    }
}
