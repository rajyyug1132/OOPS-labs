class Book {
    int bookId;
    String title, author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + " | Title: " + title +
                " | Author: " + author + " | Price: Rs." + price);
    }

    // Overloaded search methods
    boolean search(int id) {
        return this.bookId == id;
    }

    boolean search(String t) {
        return this.title.equalsIgnoreCase(t);
    }

    // Returns the costlier of this book and the given book
    Book costlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class Program2 {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 2: Book Class ===\n");

        Book[] books = {
            new Book(101, "Java Complete Reference", "Herbert Schildt", 650.0),
            new Book(102, "Data Structures", "Seymour Lipschutz", 480.0),
            new Book(103, "Operating Systems", "Galvin", 720.5)
        };

        System.out.println("--- All Books ---");
        for (Book b : books) b.display();

        System.out.println("\n--- Search by Book ID (102) ---");
        boolean found = false;
        for (Book b : books)
            if (b.search(102)) { b.display(); found = true; }
        if (!found) System.out.println("Book not found.");

        System.out.println("\n--- Search by Title (Operating Systems) ---");
        found = false;
        for (Book b : books)
            if (b.search("Operating Systems")) { b.display(); found = true; }
        if (!found) System.out.println("Book not found.");

        System.out.println("\n--- Costlier Book (Book 1 vs Book 2) ---");
        books[0].costlier(books[1]).display();

        System.out.println("\n--- Costlier Book (Book 2 vs Book 3) ---");
        books[1].costlier(books[2]).display();

        System.out.println("\nTotal books created: " + Book.totalBooks);
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
