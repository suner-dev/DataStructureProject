
import java.util.HashMap;
import java.util.Map;

public class Library {
    private Book[] books;
    private int size;
    private ActivityStack activityStack;

    public Library(int capacity) {
        books = new Book[capacity];
        size = 0;
        activityStack = new ActivityStack();
    }

    public void addBook(Book book) {
        if (size < books.length) {
            books[size] = book;
            size++;
            activityStack.push("Added: " + book.getTitle());
        } else {
            throw new IllegalStateException("Library is full. Maximum capacity: " + books.length);
        }
    }

    public void removeBookByIndex(int index) {
        if (index >= 0 && index < size) {
            String title = books[index].getTitle();
            for (int i = index; i < size - 1; i++) {
                books[i] = books[i + 1];
            }
            books[size - 1] = null;
            size--;
            activityStack.push("Removed: " + title);
        }
    }

    public boolean removeBookByISBN(String isbn) {
        for (int i = 0; i < size; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                String title = books[i].getTitle();
                for (int j = i; j < size - 1; j++) {
                    books[j] = books[j + 1];
                }
                books[size - 1] = null;
                size--;
                activityStack.push("Removed: " + title + " (ISBN: " + isbn + ")");
                return true;
            }
        }
        return false;
    }

    public boolean updateBookByISBN(String isbn, String newTitle, String newAuthor, int newYear, String newGenre) {
        for (int i = 0; i < size; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                books[i].setTitle(newTitle);
                books[i].setAuthor(newAuthor);
                books[i].setPublicationYear(newYear);
                books[i].setGenre(newGenre);
                activityStack.push("Updated: " + newTitle + " (ISBN: " + isbn + ")");
                return true;
            }
        }
        return false;
    }

    public Map<String, Integer> getBooksByGenre() {
        Map<String, Integer> genreCount = new HashMap<>();
        for (int i = 0; i < size; i++) {
            String genre = books[i].getGenre();
            genreCount.put(genre, genreCount.getOrDefault(genre, 0) + 1);
        }
        return genreCount;
    }

    public Book getOldestBook() {
        if (size == 0) return null;
        Book oldest = books[0];
        for (int i = 1; i < size; i++) {
            if (books[i].getPublicationYear() < oldest.getPublicationYear()) {
                oldest = books[i];
            }
        }
        return oldest;
    }

    public Book getNewestBook() {
        if (size == 0) return null;
        Book newest = books[0];
        for (int i = 1; i < size; i++) {
            if (books[i].getPublicationYear() > newest.getPublicationYear()) {
                newest = books[i];
            }
        }
        return newest;
    }

    public Book[] getBooks() {
        return books;
    }

    public int getSize() {
        return size;
    }

    public ActivityStack getActivityStack() {
        return activityStack;
    }

    public int getCapacity() {
        return books.length;
    }
}
