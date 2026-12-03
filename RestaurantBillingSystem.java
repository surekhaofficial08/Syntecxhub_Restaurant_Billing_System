
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class RestaurantBillingSystem {

    private Scanner scanner = new Scanner(System.in);

    private List<MenuItem> menu = new ArrayList<>();

    private int nextItemId = 1;

    private static final double GST_RATE = 0.05;

    // Constructor
    public RestaurantBillingSystem() {

        addInitialItem("Burger", 120);
        addInitialItem("Pizza", 250);
        addInitialItem("Sandwich", 100);
        addInitialItem("Pasta", 180);
        addInitialItem("French Fries", 90);
        addInitialItem("Coffee", 60);
        addInitialItem("Fresh Juice", 80);
    }

    // Add initial food items
    private void addInitialItem(String name, double price) {

        menu.add(new MenuItem(nextItemId++, name, price));
    }

    // Start the application
    public void run() {

        boolean running = true;

        while (running) {

            System.out.println("\n==================================");
            System.out.println("     RESTAURANT BILLING SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Customer Section");
            System.out.println("2. Admin Section");
            System.out.println("0. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    customerSection();
                    break;

                case 2:
                    adminSection();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Display available food items
    private void displayMenu() {

        System.out.println("\n========== FOOD MENU ==========");

        if (menu.isEmpty()) {
            System.out.println("No food items available.");
            return;
        }

        System.out.printf("%-8s %-20s %10s%n",
                "ID", "Food Item", "Price");

        System.out.println("--------------------------------------");

        for (MenuItem item : menu) {

            System.out.printf("%-8d %-20s Rs. %7.2f%n",
                    item.getId(),
                    item.getName(),
                    item.getPrice());
        }
    }

    // Customer section
    private void customerSection() {

        if (menu.isEmpty()) {
            System.out.println("Sorry! Menu is empty.");
            return;
        }

        Map<MenuItem, Integer> cart = new LinkedHashMap<>();

        while (true) {

            displayMenu();

            System.out.println("\nEnter 0 to finish ordering.");

            int itemId = readInt("Enter Food Item ID: ");

            if (itemId == 0) {
                break;
            }

            MenuItem selectedItem = findItem(itemId);

            if (selectedItem == null) {
                System.out.println("Invalid Food Item ID!");
                continue;
            }

            int quantity = readInt("Enter Quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }

            cart.merge(selectedItem, quantity, Integer::sum);

            System.out.println(selectedItem.getName()
                    + " added to your order!");
        }

        if (cart.isEmpty()) {
            System.out.println("No items ordered.");
        } else {
            generateReceipt(cart);
        }
    }

    // Find a food item using ID
    private MenuItem findItem(int id) {

        for (MenuItem item : menu) {

            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    // Generate final receipt
    private void generateReceipt(Map<MenuItem, Integer> cart) {

        double subtotal = 0;

        System.out.println("\n==============================================");
        System.out.println("              RESTAURANT RECEIPT");
        System.out.println("==============================================");

        System.out.printf("%-18s %5s %10s %12s%n",
                "Item", "Qty", "Price", "Total");

        System.out.println("----------------------------------------------");

        for (Map.Entry<MenuItem, Integer> entry
                : cart.entrySet()) {

            MenuItem item = entry.getKey();

            int quantity = entry.getValue();

            double itemTotal = item.getPrice() * quantity;

            subtotal += itemTotal;

            System.out.printf("%-18s %5d %10.2f %12.2f%n",
                    item.getName(),
                    quantity,
                    item.getPrice(),
                    itemTotal);
        }

        double gst = subtotal * GST_RATE;

        double finalTotal = subtotal + gst;

        System.out.println("----------------------------------------------");

        System.out.printf("Subtotal       : Rs. %.2f%n", subtotal);

        System.out.printf("GST (%.0f%%)       : Rs. %.2f%n",
                GST_RATE * 100, gst);

        System.out.println("----------------------------------------------");

        System.out.printf("FINAL TOTAL    : Rs. %.2f%n", finalTotal);

        System.out.println("==============================================");

        System.out.println("       THANK YOU! VISIT AGAIN!");

        System.out.println("==============================================");
    }

    // Admin section
    private void adminSection() {

        boolean adminRunning = true;

        while (adminRunning) {

            System.out.println("\n========== ADMIN SECTION ==========");

            System.out.println("1. View Menu");
            System.out.println("2. Add Food Item");
            System.out.println("3. Remove Food Item");
            System.out.println("0. Back to Main Menu");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    displayMenu();
                    break;

                case 2:
                    addFoodItem();
                    break;

                case 3:
                    removeFoodItem();
                    break;

                case 0:
                    adminRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add new food item dynamically
    private void addFoodItem() {

        String name = readString("Enter Food Name: ");

        double price = readDouble("Enter Food Price: ");

        MenuItem newItem =
                new MenuItem(nextItemId++, name, price);

        menu.add(newItem);

        System.out.println("Food item added successfully!");
    }

    // Remove existing food item
    private void removeFoodItem() {

        displayMenu();

        if (menu.isEmpty()) {
            return;
        }

        int id = readInt("Enter Food Item ID to remove: ");

        MenuItem item = findItem(id);

        if (item == null) {

            System.out.println("Food item not found!");

        } else {

            menu.remove(item);

            System.out.println(item.getName()
                    + " removed successfully!");
        }
    }

    // Read integer input safely
    private int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read positive decimal input
    private double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                double value = Double.parseDouble(input);

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println("Enter a valid positive price.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read non-empty text
    private String readString(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Name cannot be empty.");
        }
    }
}
