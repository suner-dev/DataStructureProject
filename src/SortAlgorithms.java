

public class SortAlgorithms {

    public static void bubbleSortByTitle(Book[] books, int size) {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (books[j].getTitle().compareToIgnoreCase(books[j + 1].getTitle()) > 0) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSortByAuthor(Book[] books, int size) {
        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (books[j].getAuthor().compareToIgnoreCase(books[minIndex].getAuthor()) < 0) {
                    minIndex = j;
                }
            }
            Book temp = books[minIndex];
            books[minIndex] = books[i];
            books[i] = temp;
        }
    }

    public static void quickSortByYear(Book[] books, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByYear(books, low, high);
            quickSortByYear(books, low, pivotIndex - 1);
            quickSortByYear(books, pivotIndex + 1, high);
        }
    }

    private static int partitionByYear(Book[] books, int low, int high) {
        int pivot = books[high].getPublicationYear();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (books[j].getPublicationYear() <= pivot) {
                i++;
                Book temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }
        Book temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;
        return i + 1;
    }

    public static void quickSortByTitle(Book[] books, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByTitle(books, low, high);
            quickSortByTitle(books, low, pivotIndex - 1);
            quickSortByTitle(books, pivotIndex + 1, high);
        }
    }

    private static int partitionByTitle(Book[] books, int low, int high) {
        String pivot = books[high].getTitle();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (books[j].getTitle().compareToIgnoreCase(pivot) <= 0) {
                i++;
                Book temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }
        Book temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;
        return i + 1;
    }

    public static void quickSortByGenre(Book[] books, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByGenre(books, low, high);
            quickSortByGenre(books, low, pivotIndex - 1);
            quickSortByGenre(books, pivotIndex + 1, high);
        }
    }

    private static int partitionByGenre(Book[] books, int low, int high) {
        String pivot = books[high].getGenre();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (books[j].getGenre().compareToIgnoreCase(pivot) <= 0) {
                i++;
                Book temp = books[i];
                books[i] = books[j];
                books[j] = temp;
            }
        }
        Book temp = books[i + 1];
        books[i + 1] = books[high];
        books[high] = temp;
        return i + 1;
    }
}
