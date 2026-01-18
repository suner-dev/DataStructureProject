

import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private Library library;
    private Scanner scanner;

    public ConsoleUI(Library library) {
        this.library = library;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        displayWelcome();
        boolean running = true;

        while (running) {
            try {
                displayMenu();
                int choice = getIntInput();

                switch (choice) {
                    case 1 -> addBook();
                    case 2 -> searchBook();
                    case 3 -> sortBooks();
                    case 4 -> removeBook();
                    case 5 -> updateBook();
                    case 6 -> displayAllBooks();
                    case 7 -> displayStatistics();
                    case 8 -> borrowBook();
                    case 9 -> viewBorrowingHistory();
                    case 10 -> showRecentActivities();
                    case 11 -> {
                        running = false;
                        displayGoodbye();
                    }
                    default -> System.out.println(Formatter.error("Invalid choice. Please enter 1-11."));
                }

            } catch (InputMismatchException e) {
                System.out.println(Formatter.error("Invalid input. Please enter a number."));
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println(Formatter.error("An error occurred: " + e.getMessage()));
            }
        }
    }

    private void displayWelcome() {
        System.out.println("\n" + "═".repeat(100));
        System.out.println("║" + " ".repeat(98) + "║");
        System.out.println("║" + " ".repeat(30) + " LIBRARY MANAGEMENT SYSTEM " + " ".repeat(37) + "║");
        System.out.println("║" + " ".repeat(35) + "Data Structures & Algorithms" + " ".repeat(37) + "║");
        System.out.println("║" + " ".repeat(98) + "║");
        System.out.println("═".repeat(100));
        System.out.println(Formatter.info("System initialized successfully"));
    }

    private void displayMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                        MAIN MENU                              ║");
        System.out.println("  ╠═══════════════════════════════════════════════════════════════╣");
        System.out.println("  ║  1. ➕  Add Book                                               ║");
        System.out.println("  ║  2.   Search Book                                             ║");
        System.out.println("  ║  3.   Sort Books                                              ║");
        System.out.println("  ║  4. ❌  Remove Book                                            ║");
        System.out.println("  ║  5.    Update Book                                            ║");
        System.out.println("  ║  6.   Display All Books                                       ║");
        System.out.println("  ║  7.   View Statistics                                         ║");
        System.out.println("  ║  8.   Borrow a Book                                           ║");
        System.out.println("  ║  9.   View Borrowing History                                  ║");
        System.out.println("  ║  10.  View Recent Activities                                  ║");
        System.out.println("  ║  11.  Exit                                                    ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════════════╝");
        System.out.print("Choose an option (1-11): ");
    }

    private void addBook() {
        System.out.println(Formatter.header("ADD NEW BOOK"));

        System.out.print("Title: ");
        String title = scanner.nextLine();
        if (!InputValidator.isValidString(title)) {
            System.out.println(Formatter.error("Title cannot be empty."));
            return;
        }

        System.out.print("Author: ");
        String author = scanner.nextLine();
        if (!InputValidator.isValidString(author)) {
            System.out.println(Formatter.error("Author cannot be empty."));
            return;
        }

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        if (!InputValidator.isValidISBN(isbn)) {
            System.out.println(Formatter.error("Invalid ISBN format. Use 3-13 digits."));
            return;
        }

        System.out.print("Publication Year: ");
        int year;
        try {
            year = getIntInput();
            if (!InputValidator.isValidYear(year)) {
                System.out.println(Formatter.error("Invalid year. Must be between 1000 and current year."));
                return;
            }
        } catch (InputMismatchException e) {
            System.out.println(Formatter.error("Year must be a number."));
            return;
        }

        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        if (!InputValidator.isValidString(genre)) {
            System.out.println(Formatter.error("Genre cannot be empty."));
            return;
        }

        try {
            Book book = new Book(title, author, isbn, year, genre);
            library.addBook(book);
            System.out.println(Formatter.success("Book added successfully!"));
            System.out.println(Formatter.info("Library now contains " + library.getSize() + " books."));
        } catch (IllegalStateException e) {
            System.out.println(Formatter.error(e.getMessage()));
        }
    }

    private void searchBook() {
        System.out.println(Formatter.header("SEARCH BOOK"));
        System.out.println("1. By Title (Linear Search)");
        System.out.println("2. By Title (Binary Search)");
        System.out.println("3. By Author (Linear Search)");
        System.out.println("4. By ISBN (Linear Search)");
        System.out.println("5. By Genre (Show All)");

        System.out.print("\nSearch method: ");
        int choice = getIntInput();

        Book found = null;
        List<Book> results = null;

        switch (choice) {
            case 1 -> {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                found = SearchAlgorithms.linearSearchByTitle(library.getBooks(), library.getSize(), title);
            }

            case 2 -> {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                SortAlgorithms.quickSortByTitle(library.getBooks(), 0, library.getSize() - 1);
                found = SearchAlgorithms.binarySearchByTitle(library.getBooks(), library.getSize(), title);
            }

            case 3 -> {
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                found = SearchAlgorithms.linearSearchByAuthor(library.getBooks(), library.getSize(), author);
            }

            case 4 -> {
                System.out.print("Enter ISBN: ");
                String isbn = scanner.nextLine();
                found = SearchAlgorithms.linearSearchByISBN(library.getBooks(), library.getSize(), isbn);
            }

            case 5 -> {
                System.out.print("Enter genre: ");
                String genre = scanner.nextLine();
                results = SearchAlgorithms.searchByGenre(library.getBooks(), library.getSize(), genre);
            }

            default -> {
                System.out.println(Formatter.error("Invalid choice."));
                return;
            }
        }

        if (choice == 5 && results != null) {
            if (results.isEmpty()) {
                System.out.println(Formatter.warning("No books found in this genre."));
            } else {
                System.out.println(Formatter.success(results.size() + " book(s) found:"));
                displayBookList(results);
            }
        } else {
            if (found != null) {
                System.out.println(Formatter.success("Book found!"));
                System.out.println("\n" + found.toString());
            } else {
                System.out.println(Formatter.warning("Book not found."));
            }
        }
    }

    private void sortBooks() {
        System.out.println(Formatter.header("SORT BOOKS"));
        System.out.println("1. By Title (Bubble Sort - O(n²))");
        System.out.println("2. By Author (Selection Sort - O(n²))");
        System.out.println("3. By Year (Quick Sort - O(n log n))");
        System.out.println("4. By Genre (Quick Sort - O(n log n))");

        System.out.print("\nSort by: ");
        int choice = getIntInput();

        switch (choice) {
            case 1 -> {
                SortAlgorithms.bubbleSortByTitle(library.getBooks(), library.getSize());
                System.out.println(Formatter.success("Books sorted by title (Bubble Sort)."));
            }
            case 2 -> {
                SortAlgorithms.selectionSortByAuthor(library.getBooks(), library.getSize());
                System.out.println(Formatter.success("Books sorted by author (Selection Sort)."));
            }
            case 3 -> {
                SortAlgorithms.quickSortByYear(library.getBooks(), 0, library.getSize() - 1);
                System.out.println(Formatter.success("Books sorted by year (Quick Sort)."));
            }
            case 4 -> {
                SortAlgorithms.quickSortByGenre(library.getBooks(), 0, library.getSize() - 1);
                System.out.println(Formatter.success("Books sorted by genre (Quick Sort)."));
            }
            default -> {
                System.out.println(Formatter.error("Invalid choice."));
                return;
            }
        }
        library.getActivityStack().push("Sorted books");
    }

    private void removeBook() {
        System.out.println(Formatter.header("REMOVE BOOK"));
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        if (library.removeBookByISBN(isbn)) {
            System.out.println(Formatter.success("Book removed successfully."));
            System.out.println(Formatter.info("Library now contains " + library.getSize() + " books."));
        } else {
            System.out.println(Formatter.error("Book not found."));
        }
    }

    private void updateBook() {
        System.out.println(Formatter.header("UPDATE BOOK"));
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("New Title: ");
        String title = scanner.nextLine();

        System.out.print("New Author: ");
        String author = scanner.nextLine();

        System.out.print("New Publication Year: ");
        int year = getIntInput();

        System.out.print("New Genre: ");
        String genre = scanner.nextLine();

        if (library.updateBookByISBN(isbn, title, author, year, genre)) {
            System.out.println(Formatter.success("Book updated successfully."));
        } else {
            System.out.println(Formatter.error("Book not found."));
        }
    }

    private void displayAllBooks() {
        System.out.println(Formatter.header("ALL BOOKS IN LIBRARY"));

        if (library.getSize() == 0) {
            System.out.println(Formatter.warning("Library is empty. Add some books first!"));
            return;
        }

        System.out.println(Formatter.doubleSeparator());
        System.out.printf("%-5s %-30s %-25s %-15s %-10s %-15s%n",
            "No.", "Title", "Author", "ISBN", "Year", "Genre");
        System.out.println(Formatter.doubleSeparator());

        for (int i = 0; i < library.getSize(); i++) {
            System.out.println(library.getBooks()[i].toTableRow(i + 1));
        }

        System.out.println(Formatter.doubleSeparator());
        System.out.println(Formatter.info("Total: " + library.getSize() + " books"));
    }

    private void displayStatistics() {
        System.out.println(Formatter.header("LIBRARY STATISTICS"));

        if (library.getSize() == 0) {
            System.out.println(Formatter.warning("No statistics available. Library is empty."));
            return;
        }

        System.out.println("📊 General Statistics:");
        System.out.println("   Total Books: " + library.getSize());
        System.out.println("   Library Capacity: " + library.getCapacity());
        System.out.println("   Space Used: " + String.format("%.1f%%",
            (library.getSize() * 100.0 / library.getCapacity())));

        Book oldest = library.getOldestBook();
        Book newest = library.getNewestBook();

        if (oldest != null) {
            System.out.println("\n Oldest Book: " + oldest.getTitle() + " (" + oldest.getPublicationYear() + ")");
        }
        if (newest != null) {
            System.out.println(" Newest Book: " + newest.getTitle() + " (" + newest.getPublicationYear() + ")");
        }

        Map<String, Integer> genreCount = library.getBooksByGenre();
        System.out.println("\n Books by Genre:");
        for (Map.Entry<String, Integer> entry : genreCount.entrySet()) {
            System.out.println("   " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\n🕐 Activity Count: " + library.getActivityStack().size() + " actions recorded");
    }

    private void borrowBook() {
        System.out.println(Formatter.header("BORROW A BOOK"));
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        Book book = SearchAlgorithms.linearSearchByISBN(library.getBooks(), library.getSize(), isbn);

        if (book != null) {
            System.out.print("Borrower name: ");
            String borrower = scanner.nextLine();

            if (!InputValidator.isValidString(borrower)) {
                System.out.println(Formatter.error("Borrower name cannot be empty."));
                return;
            }

            book.getBorrowingHistory().addBorrower(borrower);
            library.getActivityStack().push("Borrowed: " + book.getTitle() + " by " + borrower);

            System.out.println(Formatter.success("Borrowing recorded successfully!"));
            System.out.println(Formatter.info("Book: " + book.getTitle()));
            System.out.println(Formatter.info("Borrower: " + borrower));
        } else {
            System.out.println(Formatter.error("Book not found."));
        }
    }

    private void viewBorrowingHistory() {
        System.out.println(Formatter.header("BORROWING HISTORY"));
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        Book book = SearchAlgorithms.linearSearchByISBN(library.getBooks(), library.getSize(), isbn);

        if (book != null) {
            List<String> borrowers = book.getBorrowingHistory().getBorrowers();

            if (borrowers.isEmpty()) {
                System.out.println(Formatter.info("This book has never been borrowed."));
            } else {
                System.out.println(Formatter.success("Book: " + book.getTitle()));
                System.out.println("\nBorrowing History:");
                for (int i = 0; i < borrowers.size(); i++) {
                    System.out.println("   " + (i + 1) + ". " + borrowers.get(i));
                }
                System.out.println("\nTotal borrowings: " + borrowers.size());
            }
        } else {
            System.out.println(Formatter.error("Book not found."));
        }
    }

    private void showRecentActivities() {
        System.out.println(Formatter.header("RECENT ACTIVITIES"));

        List<String> activities = library.getActivityStack().getAllActivities();

        if (activities.isEmpty()) {
            System.out.println(Formatter.warning("No activities recorded yet."));
        } else {
            System.out.println("Recent " + activities.size() + " activities:\n");
            for (int i = activities.size() - 1; i >= 0 && i >= activities.size() - 10; i--) {
                System.out.println("   • " + activities.get(i));
            }
        }
    }

    private void displayBookList(List<Book> books) {
        for (int i = 0; i < books.size(); i++) {
            System.out.println("\n" + (i + 1) + ". " + books.get(i).toString());
        }
    }

    private void displayGoodbye() {
        System.out.println("\n" + "═".repeat(100));
        System.out.println(Formatter.success("Thank you for using the Library Management System!"));
        System.out.println(Formatter.info("Goodbye!"));
        System.out.println("═".repeat(100) + "\n");
    }

    private int getIntInput() {
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
