public abstract class LibraryItem {
    private static int nextId = 1;
    private int id;
    private String title;
    private boolean available = true;

    public LibraryItem(String title) {
        this.title = title;
        this.id = nextId++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowItem() {
        if (!available) {
            throw new IllegalStateException("Item already borrowed.");
        }
        available = false;
    }

    public void borrow(String duration) {
        try {
            int days = Integer.parseInt(duration);
            if (days <= 0) throw new NumberFormatException();
            borrowItem();
            System.out.println(title + " borrowed for " + days + " days.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid duration format. Please enter a number.");
        }
    }

    public void returnItem() {
        available = true;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " (Available: " + available + ")";
    }
}


