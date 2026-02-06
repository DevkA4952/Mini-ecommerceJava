import java.util.List;
import java.util.Scanner;

public class CartUI {
    private static CartService cartService = new CartService();
    private static OrderService orderService = new OrderService();
    private static Scanner input = new Scanner(System.in);


    public CartUI(Users user) {
        int choice;
        String continueChoice = "";
        do {
            System.out.println("\n---  MY SHOPPING CART ---");
            viewCartItems(user.getUserId()); // Always show the basket first

            System.out.println("\n1.  Add Product to Cart");
            System.out.println("2.  Remove Product from Cart");
            System.out.println("3. Checkout (Buy Now)");
            System.out.println("4.  Back to Dashboard");
            System.out.print("Select an option: ");

            choice = input.nextInt();
            input.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    addToCartFlow(user.getUserId());
                    break;
                case 2:
                    removeFromCartFlow(user.getUserId());
                    break;
                case 3:
                    if (performCheckout(user.getUserId())) {
                        return; // 🚀 AUTOMATIC REDIRECT: Go back to Dashboard after success
                    }
                    break;
                case 4:
                    return; // Return to DashboardUI
                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("\nDo you want to continue, then slect(options 1-3) if u want to go back to dashboard press 4: ");
            //continueChoice = input.next();
            input.nextLine();
        }while (choice != 4);
    }

    private void viewCartItems(int userId) {
        // Using the "Tricky JOIN" method we built in Day 2!
        List<CartItem> items = cartService.viewCart(userId);
        if (items == null || items.isEmpty()) {
            System.out.println("[ Your basket is currently empty ]");
        } else {
            items.forEach(System.out::println);
        }
    }

    private void addToCartFlow(int userId) {
        System.out.print("Enter Product ID: ");
        int pid = input.nextInt();
        System.out.print("Enter Quantity: ");
        int qty = input.nextInt();

        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setPid(pid);
        cart.setQuantity(qty);

        String message = cartService.addItem(cart); // Using your CartService
        System.out.println(message);
    }

    private boolean performCheckout(int userId) {
        List<CartItem> items = cartService.viewCart(userId);
        if (items == null || items.isEmpty()) {
            System.out.println(" Cannot checkout an empty cart!");
            return false;
        }

        System.out.println("Processing your order...");
        // For a full system, you could loop through all items, 
        // but for now, we'll process the most recent checkout flow
        for (CartItem item : items) {
            orderService.processOrder(userId, item.getPid(), item.getQuantity());

            // 2. EXPLICITLY print the total from the item object so you see it!
            System.out.println("Processed: " + item.getPname() +
                    " | Qty: " + item.getQuantity() +
                    " | Item Total: Rs" + item.getTotal());
        }



        // 3. THE MAGIC LINE: Wipe the cart after all items are processed
        String result = cartService.clearCart(userId);
        System.out.println(result);

        System.out.println("Checkout Complete! Returning to Dashboard...");
        return true;
    }

    private void removeFromCartFlow(int userId) {System.out.print("Enter Product ID to remove: ");
        int pid = input.nextInt();
        // FIX: You must actually call the service to delete the row!
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setPid(pid);
        String message = cartService.removeItem(cart);
        System.out.println(message);
    }
}