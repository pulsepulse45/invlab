package inventory;

import java.util.*;

/**
 * Main business logic class that manages inventory operations.
 * Implements inventory management using Factory and Strategy patterns.
 *
 * Requirements:
 * - Use ProductFactory for creating products
 * - Use DiscountCalculator for sales with discounts
 * - Maintain product collection
 * - Provide inventory operations and statistics
 */
public class InventoryManager {

    // Collection to store products by ID
    private Map<String, Product> products;

    /**
     * Constructor
     */
    public InventoryManager() {
        this.products = new HashMap<>();
    }

    /**
     * Add product to inventory using Factory pattern
     * @param id - product identifier
     * @param name - product name
     * @param type - product type
     * @param price - product price
     * @param quantity - initial quantity
     */
    public void addProduct(String id, String name, String type, double price, int quantity) {
        try {
            Product product = ProductFactory.createProduct(id, name, type, price, quantity);
            products.put(id, product);
            System.out.println("Product added successfully: " + product);
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    /**
     * Sell product with discount using Strategy pattern
     * @param id - product identifier
     * @param quantity - quantity to sell
     * @param discountType - type of discount to apply
     */
    public void sellProduct(String id, int quantity, String discountType) {
        Product product = products.get(id);
        if (product == null) {
            System.out.println("Product not found: " + id);
            return;
        }

        if (!product.isInStock() || product.getQuantity() < quantity) {
            System.out.println("Insufficient stock for product: " + id);
            return;
        }

        // Calculate discount using Strategy pattern
        DiscountCalculator.DiscountResult discount = 
            DiscountCalculator.calculateDiscount(product, quantity, discountType);

        // Calculate total and apply discount
        double totalPrice = product.getPrice() * quantity;
        double finalPrice = totalPrice - discount.getDiscountAmount();

        // Update inventory
        product.sell(quantity);

        // Display sale information
        System.out.printf("Sale completed:%n");
        System.out.printf("Product: %s%n", product.getName());
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Original Price: $%.2f%n", totalPrice);
        System.out.printf("Discount: $%.2f (%s)%n", discount.getDiscountAmount(), discount.getDescription());
        System.out.printf("Final Price: $%.2f%n", finalPrice);
    }

    /**
     * Add stock to existing product
     * @param id - product identifier
     * @param quantity - quantity to add
     */
    public void addStock(String id, int quantity) {
        Product product = products.get(id);
        if (product == null) {
            System.out.println("Product not found: " + id);
            return;
        }
        try {
            product.addStock(quantity);
            System.out.println("Stock added successfully. New quantity: " + product.getQuantity());
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding stock: " + e.getMessage());
        }
    }

    /**
     * Display all products in inventory
     */
    public void viewInventory() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("Inventory:");
        for (Product product : products.values()) {
            System.out.println(product);
        }
    }

    /**
     * Calculate total inventory value
     * @return total value of all products
     */
    public double getInventoryValue() {
        double total = 0.0;
        for (Product product : products.values()) {
            total += product.getPrice() * product.getQuantity();
        }
        return total;
    }

    /**
     * Get products with low stock
     * @param threshold - minimum stock level
     * @return list of products below threshold
     */
    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStock = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.getQuantity() <= threshold) {
                lowStock.add(product);
            }
        }
        return lowStock;
    }

    /**
     * Display inventory statistics
     */
    public void viewStatistics() {
        System.out.println("Inventory Statistics:");
        System.out.println("Total products: " + products.size());
        System.out.printf("Total inventory value: $%.2f%n", getInventoryValue());
        List<Product> lowStock = getLowStockProducts(5);
        if (lowStock.isEmpty()) {
            System.out.println("No products with low stock (<= 5)");
        } else {
            System.out.println("Low stock products (<= 5):");
            for (Product p : lowStock) {
                System.out.println(p);
            }
        }
    }
}