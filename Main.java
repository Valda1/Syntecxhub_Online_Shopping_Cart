import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> availableProducts = new ArrayList<>();
        ArrayList<String> cart = new ArrayList<>();

        HashMap<String, Integer> cartQuantities = new HashMap<>();
        HashMap<String, Double> prices = new HashMap<>();

        availableProducts.add("Laptop");
        availableProducts.add("Mouse");
        availableProducts.add("Headphones");

        prices.put("Laptop", 500.00);
        prices.put("Mouse", 15.00);
        prices.put("Headphones", 30.50);

    }
    
}
