import java.util.ArrayList;
import java.util.Scanner;

// [INTERFACE] - Defines standard borrowing actions
interface Borrowable {
    void borrowBook(String borrower);

    void returnBook();
}

// [ABSTRACT CLASS] - Base blueprint for library items; cannot be instantiated
// directly
abstract class LibraryItem implements Borrowable {
    // [ENCAPSULATION] - Private fields accessed via getters/setters
    private String id;
    private String title;
    private String genre;
    private String dateAdded;
    private boolean isAvailable = true;
    // [STATIC FIELD] - Shared counter across all created items
    private static int itemCount = 0;

    // [CONSTRUCTOR OVERLOADING] - Default and parameterized constructors using
    // 'this'
    public LibraryItem() {
        this("000", "Untitled", "General", "2026-01-01");
    }

    public LibraryItem(String id, String title, String genre, String dateAdded) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.dateAdded = dateAdded;
        itemCount++;
    }

    // [STATIC METHOD] - Called using the class name (LibraryItem.getItemCount())
    public static int getItemCount() {
        return itemCount;
    }

    // [ENCAPSULATION - GETTERS & SETTERS]
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    protected void setAvailable(boolean status) {
        this.isAvailable = status;
    }

    // [ABSTRACT METHOD] - Must be implemented by subclasses
    public abstract void showInfo();
}

// [INHERITANCE] - EBook inherits attributes and methods from LibraryItem
class EBook extends LibraryItem {
    private String author;
    private String borrowerName = "";

    public EBook(String id, String title, String genre, String dateAdded, String author) {
        // [SUPER] - Calls parent constructor first
        super(id, title, genre, dateAdded);
        this.author = author;
    }

    // [METHOD OVERRIDING / POLYMORPHISM] - Specific implementation for EBook
    @Override
    public void borrowBook(String borrower) {
        if (isAvailable()) {
            setAvailable(false);
            this.borrowerName = borrower;
            System.out.println("Borrowed \"" + getTitle() + "\" by " + borrower + ".");
        } else {
            System.out.println("Sorry, \"" + getTitle() + "\" is already borrowed by " + borrowerName + ".");
<<<<<<< HEAD
        }
    }

    @Override
    public void returnBook() {
        if (!isAvailable()) {
            setAvailable(true);
            System.out.println("Returned \"" + getTitle() + "\".");
            this.borrowerName = "";
        } else {
            System.out.println("\"" + getTitle() + "\" is already available.");
        }
    }

    @Override
    public void showInfo() {
        String status = isAvailable() ? "Available" : "Borrowed by " + borrowerName;
        System.out.println("[" + getId() + "] " + getTitle() + " | Author: " + author +
                " | Genre: " + getGenre() + " | Date: " + getDateAdded() + " | Status: " + status);
    }
}

// [MAIN CLASS] - Must match Main.java filename
public class Main {
    // [POLYMORPHISM / UPCASTING] - List holds parent type LibraryItem
    static ArrayList<LibraryItem> books = new ArrayList<>();

    // [METHOD OVERLOADING] - Same method name, different parameters
    static LibraryItem findBook(String id) {
        for (LibraryItem item : books) {
            if (item.getId().equalsIgnoreCase(id))
                return item;
        }
        return null;
    }

    static void findBook(String keyword, boolean searchByTitle) {
        boolean found = false;
        for (LibraryItem item : books) {
            if (searchByTitle && item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                item.showInfo();
                found = true;
            }
        }
        if (!found)
            System.out.println("No matching title found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample books
        books.add(new EBook("B01", "Dosage of Serotonin", "Drama", "2026-10-15", "Vina"));
        books.add(new EBook("B02", "Java OOP Basics", "Education", "2026-08-20", "J. Cruz"));

        while (true) {
            System.out.println("\n--- E-LIBRARY MENU ---");
            System.out.println("1. View Books");
            System.out.println("2. Add Book");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Title");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Total Books Created");
            System.out.println("8. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                for (LibraryItem item : books) {
                    item.showInfo(); // Dynamic polymorphism
                }
            } else if (choice.equals("2")) {
                System.out.print("ID: ");
                String id = sc.nextLine();
                System.out.print("Title: ");
                String title = sc.nextLine();
                System.out.print("Genre: ");
                String genre = sc.nextLine();
                System.out.print("Date (YYYY-MM-DD): ");
                String date = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();

                books.add(new EBook(id, title, genre, date, author));
                System.out.println("Book added!");
            } else if (choice.equals("3")) {
                System.out.print("Enter ID: ");
                LibraryItem found = findBook(sc.nextLine());
                if (found != null)
                    found.showInfo();
                else
                    System.out.println("Book not found.");
            } else if (choice.equals("4")) {
                System.out.print("Enter Title keyword: ");
                findBook(sc.nextLine(), true);
            } else if (choice.equals("5")) {
                System.out.print("Enter Book ID to borrow: ");
                LibraryItem item = findBook(sc.nextLine());
                if (item != null) {
                    System.out.print("Your Name: ");
                    item.borrowBook(sc.nextLine());
                } else {
                    System.out.println("Book not found.");
                }
            } else if (choice.equals("6")) {
                System.out.print("Enter Book ID to return: ");
                LibraryItem item = findBook(sc.nextLine());
                if (item != null)
                    item.returnBook();
                else
                    System.out.println("Book not found.");
            } else if (choice.equals("7")) {
                System.out.println("Total books created: " + LibraryItem.getItemCount());
            } else if (choice.equals("8")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}
=======
        }
>>>>>>> d93f5d5c0451860f563913c21efa2b9de7fb3bb8
