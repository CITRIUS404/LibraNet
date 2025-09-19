import java.util.*;

public class LibraryManager {
    private List<LibraryItem> items = new ArrayList<>();
    private Map<Integer, Integer> fines = new HashMap<>();

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public boolean removeItem(String title) {
        return items.removeIf(i -> i.getTitle().equalsIgnoreCase(title));
    }

    public LibraryItem searchItem(String title) {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) return item;
        }
        return null;
    }

    public List<LibraryItem> getItems() {
        return items;
    }

    public void recordFine(int itemId, int daysLate) {
        fines.put(itemId, daysLate * 10);
    }

    public void showFines() {
        System.out.println("Outstanding Fines:");
        for (Map.Entry<Integer, Integer> entry : fines.entrySet()) {
            System.out.println("Item ID " + entry.getKey() + ": Rs " + entry.getValue());
        }
    }

    public void searchByType(String type) {
        for (LibraryItem item : items) {
            if (item.getClass().getSimpleName().equalsIgnoreCase(type)) {
                System.out.println(item);
            }
        }
    }
}
