

public class Main {
    public static void main(String[] args) {
        Library library = new Library(100);
        ConsoleUI ui = new ConsoleUI(library);
        
        library.addBook(new Book("Clean Code", "Robert Martin", "111", 2008, "Programming"));
        library.addBook(new Book("Design Patterns", "Gang of Four", "222", 1994, "Software Engineering"));
        library.addBook(new Book("Algorithms", "CLRS", "333", 2009, "Computer Science"));
        library.addBook(new Book("Introduction to Java", "James Gosling", "444", 1995, "Programming"));
        library.addBook(new Book("Data Structures", "Mark Weiss", "555", 1997, "Computer Science"));
        library.addBook(new Book("The Art of Programming", "Donald Knuth", "666", 1968, "Computer Science"));
        library.addBook(new Book("Refactoring", "Martin Fowler", "777", 1999, "Software Engineering"));
        library.addBook(new Book("Code Complete", "Steve McConnell", "888", 2004, "Programming"));
        
        ui.start();
    }
}
