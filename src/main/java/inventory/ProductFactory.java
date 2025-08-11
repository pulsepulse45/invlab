package inventory;

/**
 * Factory class for creating Product objects with business rules.
 * Implements the Factory pattern with product type validation and pricing rules.
 */
public class ProductFactory {

    // Product type constants
    public static final String BOOK_TYPE = "BOOK";
    public static final String ELECTRONICS_TYPE = "ELECTRONICS";

    /**
     * Factory method to create products with business rules
     * @param id - product identifier
     * @param name - product name
     * @param type - product type (must be BOOK or ELECTRONICS)
     * @param price - product price (must meet minimum requirements)
     * @param quantity - initial stock quantity
     * @return new Product instance
     * @throws IllegalArgumentException if validation fails
     */
    public static Product createProduct(String id, String name, String type, double price, int quantity) {
        // Validate product type
        if (!BOOK_TYPE.equals(type) && !ELECTRONICS_TYPE.equals(type)) {
            throw new IllegalArgumentException("Invalid product type: " + type);
        }

        // Apply business rules based on type
        if (BOOK_TYPE.equals(type) && price < 5.0) {
            throw new IllegalArgumentException("Books must have minimum price of $5.00");
        }
        if (ELECTRONICS_TYPE.equals(type) && price < 10.0) {
            throw new IllegalArgumentException("Electronics must have minimum price of $10.00");
        }

        // Create and return Product instance
        return new Product(id, name, type, price, quantity);
    }

    // Optional helper methods for validation (not strictly required)
    // private static boolean isValidProductType(String type) { ... }
    // private static void validateBusinessRules(String type, double price) { ... }
}