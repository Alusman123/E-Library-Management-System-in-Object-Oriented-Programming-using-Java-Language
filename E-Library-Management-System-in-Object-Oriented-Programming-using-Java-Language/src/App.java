import java.util.ArrayList;
import java.util.Scanner;

interface LibraryManageable {
    void addStory(WattpadStory story);

    void viewAllStories();

    void editStory(String targetTitle, String newTitle, String newGenre, String newDate);

    void deleteStory(String targetTitle);
}
