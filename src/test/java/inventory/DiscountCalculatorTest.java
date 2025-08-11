package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DiscountCalculator class.
 */
class DiscountCalculatorTest {

    private Product book;
    private Product electronics;

    @BeforeEach
    void setUp() {
        // Create test products using ProductFactory
        book = ProductFactory.createProduct("B001", "Test Book", "BOOK", 20.0, 10);
        electronics = ProductFactory.createProduct("E001", "Test Electronics", "ELECTRONICS", 100.0, 10);
    }

    @Test
    void testStudentDiscountOnBooks() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 2, "STUDENT");

        assertEquals(4.0, result.getDiscountAmount(), 0.001, "10% of $40 should be $4.0");
        assertTrue(result.getDescription().toLowerCase().contains("student discount"),
                "Description should mention student discount");
    }

    @Test
    void testStudentDiscountOnElectronics() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(electronics, 2, "STUDENT");

        assertEquals(0.0, result.getDiscountAmount(), 0.001, "No discount should be applied to electronics");
        assertTrue(result.getDescription().toLowerCase().contains("only applies to books"),
                "Description should explain why no student discount was applied");
    }

    @Test
    void testBulkDiscountValid() {
        DiscountCalculator.DiscountResult resultBook =
                DiscountCalculator.calculateDiscount(book, 5, "BULK");
        assertEquals(15.0, resultBook.getDiscountAmount(), 0.001,
                "15% of $100 should be $15.0 for bulk books");

        DiscountCalculator.DiscountResult resultElectronics =
                DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, resultElectronics.getDiscountAmount(), 0.001,
                "15% of $500 should be $75.0 for bulk electronics");

        assertTrue(resultBook.getDescription().toLowerCase().contains("bulk discount"),
                "Description should mention bulk discount");
    }

    @Test
    void testBulkDiscountInvalid() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 4, "BULK");

        assertEquals(0.0, result.getDiscountAmount(), 0.001, "No discount for quantity < 5");
        assertTrue(result.getDescription().toLowerCase().contains("5 or more"),
                "Description should explain bulk discount requirement");
    }

    @Test
    void testNoDiscount() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 3, "NONE");

        assertEquals(0.0, result.getDiscountAmount(), 0.001);
        assertEquals("No discount applied", result.getDescription());
    }

    @Test
    void testBoundaryConditions() {
        // Exactly 5 items → bulk discount should apply
        DiscountCalculator.DiscountResult bulk5 =
                DiscountCalculator.calculateDiscount(book, 5, "BULK");
        assertEquals(15.0, bulk5.getDiscountAmount(), 0.001);

        // Quantity = 1 → No bulk discount
        DiscountCalculator.DiscountResult bulk1 =
                DiscountCalculator.calculateDiscount(book, 1, "BULK");
        assertEquals(0.0, bulk1.getDiscountAmount(), 0.001);

        // Large quantities
        DiscountCalculator.DiscountResult bulk50 =
                DiscountCalculator.calculateDiscount(electronics, 50, "BULK");
        assertEquals(750.0, bulk50.getDiscountAmount(), 0.001);
    }

    @Test
    void testDiscountCalculationAccuracy() {
        // Student discount on books
        DiscountCalculator.DiscountResult studentBook =
                DiscountCalculator.calculateDiscount(book, 2, "STUDENT");
        assertEquals(4.0, studentBook.getDiscountAmount(), 0.001);

        // Bulk discount on electronics
        DiscountCalculator.DiscountResult bulkElectronics =
                DiscountCalculator.calculateDiscount(electronics, 5, "BULK");
        assertEquals(75.0, bulkElectronics.getDiscountAmount(), 0.001);
    }

    @Test
    void testCaseSensitivityOfDiscountTypes() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 5, "bulk");
        assertEquals(15.0, result.getDiscountAmount(), 0.001,
                "Discount type should be case-insensitive");
    }

    @Test
    void testInvalidDiscountType() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 3, "INVALID");
        assertEquals(0.0, result.getDiscountAmount(), 0.001);
        assertEquals("No discount applied", result.getDescription());
    }

    @Test
    void testZeroQuantity() {
        DiscountCalculator.DiscountResult result =
                DiscountCalculator.calculateDiscount(book, 0, "STUDENT");
        assertEquals(0.0, result.getDiscountAmount(), 0.001);
    }
}
