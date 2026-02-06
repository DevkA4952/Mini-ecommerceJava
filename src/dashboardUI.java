import java.util.List;
import java.util.Scanner;

public class dashboardUI {
    // 1. Hiring our Managers
    private static ProductService productService = new ProductService();
    private static Scanner input = new Scanner(System.in);


    public dashboardUI(Users user) {
        int choice;
        String continueChoice = "";

        do {
            System.out.println("\n--- USER DASHBOARD ---");
            System.out.println("Welcome, " + user.getUsername() + "!");
            System.out.println("1. View Product Catalog");
            System.out.println("2.  Go to My Cart");
            System.out.println("3.  View Order History");
            System.out.println("4.  Logout");
            System.out.print("Select an option: ");

            choice = input.nextInt();
            input.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    displayCatalog();
                    break;
                case 2:
                    // Passing the user and scanner to the Cart UI
                    new CartUI(user);
                    break;
                case 3:
                    showHistory(user.getUserId());
                    break;
                case 4:
                    System.out.println("Logging out...");
                    return; // Exits the constructor and returns to LoginUI
                default:
                    System.out.println("Invalid selection.");
            }
           // System.out.print("\nDo you want to go back to the Main Entrance? (y/n): ");
           // continueChoice = input.next();
            //input.nextLine();
        } while (choice != 4);
    }

    private void displayCatalog() {
        System.out.println("\n--- STORE CATALOG ---");
        List<Product> products = productService.allProductList(); //

        if (products == null || products.isEmpty()) {
            System.out.println("The store is currently empty.");
        } else {
            System.out.println("ID | Name | Price | Stock");
            System.out.println("---------------------------");
            for (Product p : products) {
                System.out.println(p.getPid() + " | " + p.getPname() + " | ₹" + p.getPrice() + " | Qty: " + p.getStock());
            }
        }
    }

    // Inside dashboardUI.java
    private void showHistory(int userId) {
        System.out.println("\n---YOUR PURCHASE HISTORY ---");

        // 1. You need an OrderService instance (make sure it's declared at the top)
        OrderService orderService = new OrderService();

        // 2. Call the service to get the list of orders
        List<Order> history = orderService.getUserOrderHistory(userId);

        if (history == null || history.isEmpty()) {
            System.out.println("No previous orders found. Start shopping!");
        } else {
            System.out.println("Order ID | Product ID | Date | Qty | Total");
            System.out.println("--------------------------------------------");
            for (Order o : history) {
                System.out.println(o.getOid() + " | " + o.getPid() + " | " +
                        o.getOrderDate() + " | " + o.getQuantity() +
                        " | Rs" + o.getTotalPrice());
            }
        }
    }
}