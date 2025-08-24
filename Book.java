class Book {
    // Fields
    private String title;
    private String author;
    private double price;

    // Constructor 1: No parameters (default book)
    Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
    }

    // Constructor 2: Title and Author
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0; // default price
    }

    // Constructor 3: Title, Author, and Price
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
        System.out.println("--------------------------");
    }

    // Main method to test Book class
    public static void main(String[] args) {
        // Creating book objects using different constructors
        Book book1 = new Book(); // default book
        Book book2 = new Book("1984", "George Orwell"); // title & author
        Book book3 = new Book("The Alchemist", "Paulo Coelho", 12.99); // title, author, price

        // Display book information
        book1.displayInfo();
        book2.displayInfo();
        book3.displayInfo();
    }
}
