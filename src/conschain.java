class Book {
    String title;
    double price;

    // Constructor 1
    Book() {
        this("Unknown", 0);  // constructor chaining
    }

    // Constructor 2
    Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    void show() {
        System.out.println(title + " - $" + price);
    }
}
public class conschain {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Java Basics", 29.99);

        b1.show();
        b2.show();
    }
}
