public class Store {
    public static void main(String[] args) {
        // 1. Welcome Message
        System.out.println("==========================================");
        System.out.println("         WELCOME TO MY STORE             ");
        System.out.println("==========================================");

        // 2. Start the Machine
        // This launches the LoginUI constructor, which starts the
        // first loop of your application.
        try {
            new loginUI();
        } catch (Exception e) {
            System.out.println(" CRITICAL SYSTEM ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}