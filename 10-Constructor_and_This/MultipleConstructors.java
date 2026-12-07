
// A class can have multiple constructors with different parameter lists.
// Java chooses the constructor based on the arguments provided during object creation.

class Product {
    int productId;
    int price;

    Product() {
        productId = 100;
        price = 500;
    }

    Product(int id) {
        productId = id;
        price = 500;
    }

    Product(int id, int amount) {
        productId = id;
        price = amount;
    }
}

public class MultipleConstructors {
    public static void main(String[] args) {
        
    }
}
