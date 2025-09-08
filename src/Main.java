import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Seller seller = null;

        while (true) {
            System.out.println("\nMarketplace Menu:");
            System.out.println("1. Register Seller");
            System.out.println("2. Add Product");
            System.out.println("3. View Products");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt(); scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter seller username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    seller = new Seller(username, password);
                    System.out.println("Seller registered.");
                    break;
                case 2:
                    if (seller == null) {
                        System.out.println("Register first!");
                    } else {
                        System.out.print("Enter product name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter price: ");
                        double price = scanner.nextDouble(); scanner.nextLine();
                        seller.addProduct(name, price);
                    }
                    break;
                case 3:
                    if (seller == null) {
                        System.out.println("Register first!");
                    } else {
                        seller.viewProducts();
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
