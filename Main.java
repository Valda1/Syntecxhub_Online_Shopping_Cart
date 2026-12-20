import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {

    static ArrayList<String> availableProducts = new ArrayList<>();
    static ArrayList<String> cart = new ArrayList<>();

    static HashMap<String, Integer> cartQuantities = new HashMap<>();
    static HashMap<String, Double> prices = new HashMap<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        availableProducts.add("Laptop");
        availableProducts.add("Mouse");
        availableProducts.add("Headphones");

        prices.put("Laptop", 500.00);
        prices.put("Mouse", 15.00);
        prices.put("Headphones", 30.50);

        while(true){
            displayMenu();

            int choice;

            while(true){
                if(scanner.hasNextInt()){
                    choice = scanner.nextInt();

                    if(choice >= 1 && choice <= 6){
                        break;
                    }else{
                        System.out.println("Invalid input! Press 1, 2, 3, 4, 5 or 6.");
                    }
                }else{
                    System.out.println("Invalid input! Press 1, 2, 3, 4, 5 or 6.");
                    scanner.next(); //Consume invalid input
                }
            }

            switch(choice){
            case 1:
                addProductToCart();
                break;
            case 2:
                removeProductFromCart();
                break;
            case 3:
                //viewCart();
                break;
            case 4:
                //updateQuatity();
                break;
            case 5:
                calculateTotal();
                break;
            case 6:
                System.out.println("Goodbye!");
                return;
            default:
                System.out.println("Invalid input! Press 1, 2, 3, 4, 5 or 6.");
            }

        }

    }

    public static void displayMenu(){
        System.out.println("====== ONLINE SHOPPING CART ======");
        System.out.println("\nPress");
        System.out.println("\t 1. Add item");
        System.out.println("\t 2. Remove item");
        System.out.println("\t 3. View cart");
        System.out.println("\t 4. Update quantity");
        System.out.println("\t 5. Calculate total");
        System.out.println("\t 6. Exit");
    }

    public static void addProductToCart(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name of the product you want to add to your cart:");
        String product;
        int quantity;

        while(true){
            if(scanner.hasNext()){
                product = scanner.next();

                if(availableProducts.contains(product)){
                    cart.add(product);
                    System.out.println("Enter the quantity:");
                    if(scanner.hasNextInt()){
                        quantity = scanner.nextInt();
                        cartQuantities.put(product, quantity);
                        System.out.println("Product successfully added to your cart!");
                        System.out.println("");
                        break;
                    }else{
                        System.out.println("Ivalid quantity. Try again!");
                        break;
                    }
                }else{
                    System.out.println("Sorry, this product is not available.");
                    break;
                }
            }
        }
    }

    public static void removeProductFromCart(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name of the product you want to remove from your cart:");
        String product;

        while(true){
            if(scanner.hasNext()){
                product = scanner.next();

                if(cart.contains(product)){
                    cart.remove(product);
                    cartQuantities.remove(product);
                    System.out.println("Product successfully removed from your cart!");
                    System.out.println("");
                    break;
                }else{
                    System.out.println("Sorry, this product is not in your cart.");
                    break;
                }
            }
        }

    }

    public static void calculateTotal(){
        double total = 0;

        for(String product : cart){
            double price = prices.get(product);
            int quantity = cartQuantities.get(product);

            total += price * quantity;
        }

        System.out.println("Total price: " + total + " EUR");
        System.out.println("");
    }
    
}
