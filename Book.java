// Book.java
import java.util.ArrayList;
class Book {
    private String title; private String author;private String isbn;
    public Book(String title, String author, String isbn) {
        this.title = title;this.author = author;this.isbn = isbn;}
    public String getTitle() {return title; }
    public String toString() {return title + " by " + author + ", ISBN: " + isbn;}
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        // Add books
books.add(new Book("The Pragmatic Programmer", "Andy Hunt, Dave Thoomes", "9886523012"));
        books.add(new Book("Clean Code", "Robert Cecil Martin", "9780134686097"));
    books.add(new Book("Effective Java", "Joshua Bloch", "9508132562"));
        // Display list of books
        System.out.println("List of books:");
        for (Book book : books) { System.out.println(book);}
        // Remove a book by title
        System.out.println("\nAfter removing Clean Code:");
        books.removeIf(book -> book.getTitle().equals("Clean Code"));
        // Display updated list of books
        System.out.println("List of books:");
        for (Book book : books) {
            System.out.println(book);}}}