
public class Book {

    String title;
    String author;
    float price;

    // Read method
    public void read() {
        System.out.println("Reading a Book");
    }

    // Close method
    public void close() {
        System.out.println("Closing a Book");
    }

    // Find Book method
    public String findBook(String title) {
        if (this.title.equals(title)) {
            return "available";
        }
        return "not available";
    }

    // Default Constructor
    public Book() {
        this.title = "unknown";
        this.author = "unknown";
        this.price = 299.0f;
    }

    // Parameterized Constructor (2 parameters)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 299.0f;
    }

    // Parameterized Constructor (3 parameters)
    public Book(String title, String author, float price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {

        // Object 1: Default Constructor
        Book book = new Book();

        System.out.println("Book 1:");
        System.out.println(book.title);
        System.out.println(book.author);
        System.out.println(book.price);

        book.read();
        book.close();

        System.out.println(book.findBook("unknown"));

        // Object 2: Two Parameter Constructor
        Book book1 = new Book("test1", "abc");

        System.out.println("\nBook 2:");
        System.out.println(book1.title);
        System.out.println(book1.author);
        System.out.println(book1.price);

        // Object 3: Three Parameter Constructor
        Book book2 = new Book("Python", "James", 500.0f);

        System.out.println("\nBook 3:");
        System.out.println(book2.title);
        System.out.println(book2.author);
        System.out.println(book2.price);
    }
}

