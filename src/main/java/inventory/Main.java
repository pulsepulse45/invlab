package inventory;

import java.util.Scanner;

/**
 * Main class providing command-line interface for the inventory system.
 */
public class Main {

    private static InventoryManager manager;
    private static Scanner scanner;

    public static void main(String[] args) {
        manager = new InventoryManager();
        scanner = new Scanner(System.in);
        loadSampleData();

        System.out.println("Welcome to Inventory Management System!");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getChoice();
            running = handleChoice(choice);
            System.out.println();
        }
        System.out.println("Thank you for using the Inventory Management System!");
    }

    /**
     * Load sample data for testing
     */
    private static void loadSampleData() {
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 8);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        manager.addProduct("E002", "Mouse", "ELECTRONICS", 25.99, 15);
    }

    /**
     * Display main menu options
     */
    private static void showMenu() {
        System.out.println("=== MAIN MENU ===");
        System.out.println("1. Add Product");
        System.out.println("2. View Inventory");
        System.out.println("3. Sell Product");
        System.out.println("4. Add Stock");
        System.out.println("5. View Statistics");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    /**
     * Get user choice with input validation
     * @return user's menu choice
     */
    private static int getChoice() {
        int choice = 0;
        while (true) {
            String input = scanner.nextLine();
            try {
                choice = Integer.parseInt(input.trim());
                if (choice >= 1 && choice <= 6) {
                    break;
                } else {
                    System.out.print("Please enter a number between 1 and 6: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        return choice;
    }

    /**
     * Handle user menu choice
     * @param choice - user's selected option
     * @return false if exiting, true otherwise
     */
    private static boolean handleChoice(int choice) {
        switch (choice) {
            case 1:
                addProduct();
                break;
            case 2:
                manager.viewInventory();
                break;
            case 3:
                sellProduct();
                break;
            case 4:
                addStock();
                break;
            case 5:
                manager.viewStatistics();
                break;
            case 6:
                return false;
            default:
                System.out.println("Invalid choice.");
        }
        return true;
    }

    /**
     * Handle adding new product
     */
    private static void addProduct() {
        System.out.print("Enter product ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter product type (BOOK/ELECTRONICS): ");
        String type = scanner.nextLine().trim().toUpperCase();
        double price = getDoubleInput("Enter product price: ");
        int quantity = getIntInput("Enter initial quantity: ");
        manager.addProduct(id, name, type, price, quantity);
    }

    /**
     * Handle selling product
     */
    private static void sellProduct() {
        System.out.print("Enter product ID to sell: ");
        String id = scanner.nextLine().trim();
        int quantity = getIntInput("Enter quantity to sell: ");
        System.out.print("Enter discount type (STUDENT/BULK/NONE): ");
        String discountType = scanner.nextLine().trim().toUpperCase();
        manager.sellProduct(id, quantity, discountType);
    }

    /**
     * Handle adding stock
     */
    private static void addStock() {
        System.out.print("Enter product ID to add stock: ");
        String id = scanner.nextLine().trim();
        int quantity = getIntInput("Enter quantity to add: ");
        manager.addStock(id, quantity);
    }

    // Helper methods for input validation
    private static int getIntInput(String prompt) {
        int value = 0;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                value = Integer.parseInt(input.trim());
                if (value >= 0) {
                    break;
                } else {
                    System.out.println("Please enter a non-negative integer.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
        return value;
    }

    private static double getDoubleInput(String prompt) {
        double value = 0.0;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                value = Double.parseDouble(input.trim());
                if (value >= 0.0) {
                    break;
                } else {
                    System.out.println("Please enter a non-negative number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
        return value;
    }
}