import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Product> availableProducts = new ArrayList<>();

        availableProducts.add(new Product("Laptop", 500.00, 10));
        availableProducts.add(new Product("Mouse", 15.00, 10));
        availableProducts.add(new Product("Headphones", 30.50, 10));
    }
    
}
