import java.util.*;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Add Audiobook");
            System.out.println("3. Add E-Magazine");
            System.out.println("4. Borrow Item");
            System.out.println("5. Return Item");
            System.out.println("6. Search by Type");
            System.out.println("7. Show Fines");
            System.out.println("8. Exit");
            System.out.print("Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String bookTitle = sc.nextLine();
                    System.out.print("Page count: ");
                    int pages = Integer.parseInt(sc.nextLine());
                    manager.addItem(new Book(bookTitle, pages));
                    break;
                case 2:
                    System.out.print("Title: ");
                    String audioTitle = sc.nextLine();
                    System.out.print("Duration (minutes): ");
                    int duration = Integer.parseInt(sc.nextLine());
                    manager.addItem(new Audiobook(audioTitle, duration));
                    break;
                case 3:
                    System.out.print("Title: ");
                    String magTitle = sc.nextLine();
                    System.out.print("Issue number: ");
                    int issue = Integer.parseInt(sc.nextLine());
                    manager.addItem(new EMagazine(magTitle, issue));
                    break;
                case 4:
                    System.out.print("Item ID: ");
                    int borrowId = Integer.parseInt(sc.nextLine());
                    System.out.print("Duration (days): ");
                    String dur = sc.nextLine();
                    for (LibraryItem item : manager.getItems()) {
                        if (item.getId() == borrowId) {
                            item.borrow(dur);
                        }
                    }
                    break;
                case 5:
                    System.out.print("Item ID: ");
                    int returnId = Integer.parseInt(sc.nextLine());
                    System.out.print("Days late: ");
                    int daysLate = Integer.parseInt(sc.nextLine());
                    for (LibraryItem item : manager.getItems()) {
                        if (item.getId() == returnId) {
                            item.returnItem();
                            if (daysLate > 0) manager.recordFine(returnId, daysLate);
                        }
                    }
                    break;
                case 6:
                    System.out.print("Type (Book/Audiobook/EMagazine): ");
                    manager.searchByType(sc.nextLine());
                    break;
                case 7:
                    manager.showFines();
                    break;
                case 8:
                    return;
            }
        }
    }
}

