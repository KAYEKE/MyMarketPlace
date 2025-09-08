import java.util.ArrayList;

public class Seller extends User implements MarketplaceActions {
    private ArrayList<String> productNames;
    private ArrayList<Double> productPrices;

    public Seller(String username, String password) {
        super(username, password);
        productNames = new ArrayList<>();
        productPrices = new ArrayList<>();
    }

    @Override
    public void addProduct(String productName, double price) {
        productNames.add(productName);
        productPrices.add(price);
        System.out.println("Product added successfully.");
    }

    @Override
    public void viewProducts() {
        if (productNames.isEmpty()) {
            System.out.println("No products available.");
        } else {
            System.out.println("Product List:");
            for (int i = 0; i < productNames.size(); i++) {
                System.out.printf("%d. %s - $%.2f\n", i + 1, productNames.get(i), productPrices.get(i));
            }
        }
    }
}
