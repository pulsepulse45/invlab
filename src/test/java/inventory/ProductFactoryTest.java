package inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ProductFactory class.
 */
class ProductFactoryTest {

    @Test
    void testCreateValidBook() {
        Product book = ProductFactory.createProduct("B001", "Java Book", "BOOK", 15.99, 5);
        assertNotNull(book);
        assertEquals("B001", book.getId());
        assertEquals("Java Book", book.getName());
        assertEquals("BOOK", book.getType());
        assertEquals(15.99, book.getPrice());
        assertEquals(5, book.getQuantity());
    }

    @Test
    void testCreateValidElectronics() {
        Product electronics = ProductFactory.createProduct("E001", "Laptop", "ELECTRONICS", 499.99, 3);
        assertNotNull(electronics);
        assertEquals("E001", electronics.getId());
        assertEquals("Laptop", electronics.getName());
        assertEquals("ELECTRONICS", electronics.getType());
        assertEquals(499.99, electronics.getPrice());
        assertEquals(3, electronics.getQuantity());
    }

    @Test
    void testBookMinimumPriceValidation() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("B002", "Cheap Book", "BOOK", 3.99, 5);
        });
        assertTrue(e.getMessage().toLowerCase().contains("minimum price"));
    }

    @Test
    void testElectronicsMinimumPriceValidation() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("E002", "Cheap Mouse", "ELECTRONICS", 5.99, 4);
        });
        assertTrue(e.getMessage().toLowerCase().contains("minimum price"));
    }

    @Test
    void testInvalidProductType() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("X001", "Mystery", "TOY", 15.0, 2);
        });
        assertTrue(e.getMessage().toLowerCase().contains("invalid product type"));
    }

    @Test
    void testBoundaryConditions() {
        // Book at exactly $5.00
        Product book = ProductFactory.createProduct("B003", "Boundary Book", "BOOK", 5.00, 2);
        assertNotNull(book);
        assertEquals(5.00, book.getPrice());

        // Electronics at exactly $10.00
        Product electronics = ProductFactory.createProduct("E003", "Boundary Electronics", "ELECTRONICS", 10.00, 1);
        assertNotNull(electronics);
        assertEquals(10.00, electronics.getPrice());
    }

    @Test
    void testNegativeQuantity() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            ProductFactory.createProduct("B004", "Negative Quantity Book", "BOOK", 15.0, -1);
        });
        assertTrue(e.getMessage().toLowerCase().contains("negative"));
    }

    @Test
    void testEmptyStrings() {
        // Accepts empty strings for id and name but should still create if price/quantity valid
        Product book = ProductFactory.createProduct("", "", "BOOK", 10.0, 1);
        assertNotNull(book);
    }
}