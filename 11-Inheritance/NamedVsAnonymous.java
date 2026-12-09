
// Use a named object when you need to access the same object multiple times and anonumous when only once.

class Product {
    private String productName;
    private int price;

    Product(String productName, int price) {
        this.productName = productName;
        this.price = price;
    }

    public String getProName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }
}

public class NamedVsAnonymous {
    public static void main(String[] args) {
        
    }
}
