
import java.util.ArrayList;
import java.util.List;

public class SearchAlgorithms {

    public static Book linearSearchByTitle(Book[] books, int size, String title) {
        for (int i = 0; i < size; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }

    public static Book linearSearchByAuthor(Book[] books, int size, String author) {
        for (int i = 0; i < size; i++) {
            if (books[i].getAuthor().equalsIgnoreCase(author)) {
                return books[i];
            }
        }
        return null;
    }

    public static Book linearSearchByISBN(Book[] books, int size, String isbn) {
        for (int i = 0; i < size; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null;
    }

    public static List<Book> searchByGenre(Book[] books, int size, String genre) {
        List<Book> results = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (books[i].getGenre().equalsIgnoreCase(genre)) {
                results.add(books[i]);
            }
        }
        return results;
    }

    public static Book binarySearchByTitle(Book[] books, int size, String title) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int comparison = books[mid].getTitle().compareToIgnoreCase(title);
            if (comparison == 0) {
                return books[mid];
            } else if (comparison < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public static Book binarySearchByAuthor(Book[] books, int size, String author) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = books[mid].getAuthor().compareToIgnoreCase(author);
            if (cmp == 0) {
                return books[mid];
            } else if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }
}
