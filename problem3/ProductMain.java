package constructorstatic.problem3;

public class ProductMain {

    public static void main(String[] args) {

        // Set store name
        Product.setStoreName("Fresh Mart");

        // Create products using parameterized constructor
        Product product1 = new Product(
                "P101",
                "Rice",
                60.0,
                50
        );

        Product product2 = new Product(
                "P102",
                "Milk",
                30.0,
                20
        );

        // Create product using no-argument constructor
        Product product3 = new Product();

        // Add stock to product1
        product1.addStock(10);

        // Sell products from product1
        product1.sellProduct(15);

        // Create an array of products
        Product[] products = {
                product1,
                product2,
                product3
        };

        System.out.println();
        System.out.println("===== ALL PRODUCT DETAILS =====");
        System.out.println();

        // Print all products
        Product.printAllProducts(products);

        // Print total product count
        Product.printTotalProducts();
    }
}