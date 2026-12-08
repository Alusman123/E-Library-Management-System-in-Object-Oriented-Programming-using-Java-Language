import java.util.ArrayList;
import java.util.Scanner;

// [INTERFACE] - Defines standard borrowing actions
interface Borrowable {
    void borrowBook(String borrower);
    void returnBook();
}

// [ABSTRACT CLASS] - Base blueprint for library items; cannot be instantiated directly
abstract class LibraryItem implements Borrowable {
    // [ENCAPSULATION] - Private fields accessed via getters/setters
    private String id;
    private String title;
    private String genre;
    private String dateAdded;
    private boolean isAvailable = true;
    // [STATIC FIELD] - Shared counter across all created items
    private static int itemCount = 0;

    // [CONSTRUCTOR OVERLOADING] - Default and parameterized constructors using 'this'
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
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public String getDateAdded() { return dateAdded; }
    public boolean isAvailable() { return isAvailable; }
    protected void setAvailable(boolean status) { this.isAvailable = status; }

    // [ABSTRACT METHOD] - Must be implemented by subclasses
    public abstract void showInfo();