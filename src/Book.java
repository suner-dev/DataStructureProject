
public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private String genre;
    private BorrowingHistory borrowingHistory;

    public Book(String title, String author, String isbn, int publicationYear, String genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.borrowingHistory = new BorrowingHistory();
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public BorrowingHistory getBorrowingHistory() { return borrowingHistory; }

    @Override
    public String toString() {
        return String.format(
            "📚 %s\n   Author: %s\n   ISBN: %s\n   Year: %d\n   Genre: %s",
            title, author, isbn, publicationYear, genre
        );
    }

    public String toTableRow(int number) {
        return String.format("%-5d %-30s %-25s %-15s %-10d %-15s",
            number, truncate(title, 28), truncate(author, 23),
            isbn, publicationYear, truncate(genre, 13)
        );
    }

    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) return str;
        return str.substring(0, maxLength - 3) + "...";
    }
}
