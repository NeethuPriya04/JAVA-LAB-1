
class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 100.0;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {

        // Calling default constructor
        Book b1 = new Book();

        // Calling parameterized constructor
        Book b2 = new Book("Java Basics", "James", 500);

        // Calling overloaded constructor
        Book b3 = new Book("Python", "Guido");

        // Displaying objects
        b1.display();
        b2.display();
        b3.display();
    }
}
