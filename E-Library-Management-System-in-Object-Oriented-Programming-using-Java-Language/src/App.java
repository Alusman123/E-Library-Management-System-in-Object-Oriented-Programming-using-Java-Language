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