
// A library tracks how many book objects have been registered.

class Book {
    static int totalBook = 0;
    int bookId;

    void registerBook() {
        totalBook++;
    }
}

public class SharedCounter {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();

        b1.bookId = 101;
        b2.bookId = 102;
        b3.bookId = 103;

    }
}
