package constructorstatic.problem3;

public class Product {

    // Instance variables
    String productId;
    String productName;
    double price;
    int quantity;

    // Static variables
    static String storeName = "Default Store";
    static int totalProducts = 0;

    // Parameterized constructor
    public Product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;

        totalProducts++;
    }

    // No-argument constructor
    public Product() {
        productId = "Unknown";
        productName = "Unknown";
        price = 0.0;
        quantity = 0;

        totalProducts++;
    }

    // Method to add stock
    public void addStock(int amount) {
        quantity = quantity + amount;
    }

    // Method to sell products
    public void sellProduct(int amount) {

        if (amount <= quantity) {
            quantity = quantity - amount;
            System.out.println("Product sold successfully.");
        } else {
            System.out.println("Not enough stock available.");
        }
    }

    // Method to print product details
    public void printProductDetails() {
        System.out.println("Store Name: " + storeName);
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    // Static method to set store name
    public static void setStoreName(String name) {
        storeName = name;
    }

    // Static method to print total products
    public static void printTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }

    // Static method to print all products
    public static void printAllProducts(Product[] products) {

        for (Product product : products) {
            product.printProductDetails();
            System.out.println();
        }
    }
}