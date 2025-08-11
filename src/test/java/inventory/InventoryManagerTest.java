package inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit tests for InventoryManager class.
 */
class InventoryManagerTest {

    private InventoryManager manager;

    @BeforeEach
    void setUp() {
        manager = new InventoryManager();
    }

    @Test
    void testAddProduct() {
        manager.addProduct("B001", "Test Book", "BOOK", 20.0, 10);
        // Now check if inventory contains the product
        assertEquals(1, manager.getLowStockProducts(1000).size()); // Only one product in inventory
        List<Product> products = manager.getLowStockProducts(1000);
        assertEquals("B001", products.get(0).getId());
        assertEquals("Test Book", products.get(0).getName());
    }

    @Test
    void testAddInvalidProduct() {
        // Attempt to add invalid product (price too low)
        manager.addProduct("B002", "Invalid Book", "BOOK", 3.0, 5);
        // Inventory should still be empty
        assertEquals(0, manager.getLowStockProducts(1000).size());
    }

    @Test
    void testSellProduct() {
        manager.addProduct("B003", "Sell Book", "BOOK", 30.0, 10);
        // Sell 2 with STUDENT discount
        manager.sellProduct("B003", 2, "STUDENT");
        // Check if quantity is reduced to 8
        List<Product> products = manager.getLowStockProducts(1000);
        assertEquals(8, products.get(0).getQuantity());
        // Sell 3 with BULK discount
        manager.sellProduct("B003", 3, "BULK");
        assertEquals(5, products.get(0).getQuantity());
        // Sell 5 with NONE discount (should reduce to 0)
        manager.sellProduct("B003", 5, "NONE");
        assertEquals(0, products.get(0).getQuantity());
    }

    @Test
    void testSellInsufficientStock() {
        manager.addProduct("B004", "Few Books", "BOOK", 25.0, 1);
        // Try to sell 2 (more than stock)
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        manager.sellProduct("B004", 2, "NONE");
        String output = out.toString();
        System.setOut(System.out); // Reset output
        assertTrue(output.contains("Insufficient stock"));
        // Quantity should remain unchanged
        List<Product> products = manager.getLowStockProducts(1000);
        assertEquals(1, products.get(0).getQuantity());
    }

    @Test
    void testAddStock() {
        manager.addProduct("B005", "Restock Book", "BOOK", 15.0, 5);
        manager.addStock("B005", 3);
        List<Product> products = manager.getLowStockProducts(1000);
        assertEquals(8, products.get(0).getQuantity());
    }

    @Test
    void testInventoryValue() {
        manager.addProduct("B006", "Value Book", "BOOK", 10.0, 5); // $50
        manager.addProduct("E006", "Value Electronics", "ELECTRONICS", 100.0, 2); // $200
        double value = manager.getInventoryValue();
        assertEquals(250.0, value, 0.0001);
    }

    @Test
    void testLowStockProducts() {
        manager.addProduct("B007", "Low Book", "BOOK", 10.0, 2);
        manager.addProduct("E007", "Okay Electronics", "ELECTRONICS", 50.0, 10);
        List<Product> lowStock = manager.getLowStockProducts(5);
        assertEquals(1, lowStock.size());
        assertEquals("B007", lowStock.get(0).getId());
    }

    @Test
    void testNonExistentProduct() {
        // Selling non-existent product
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        manager.sellProduct("NOTFOUND", 1, "NONE");
        String output1 = out.toString();
        assertTrue(output1.contains("Product not found"));
        out.reset();
        // Adding stock to non-existent product
        manager.addStock("NOTFOUND", 5);
        String output2 = out.toString();
        System.setOut(System.out); // Reset output
        assertTrue(output2.contains("Product not found"));
    }

    @Test
    void testCompleteWorkflow() {
        manager.addProduct("B008", "Workflow Book", "BOOK", 25.0, 5); // Add
        manager.sellProduct("B008", 2, "BULK"); // Sell 2 (should be 3 left)
        manager.addStock("B008", 7); // Add 7 (should be 10 total)
        List<Product> products = manager.getLowStockProducts(1000);
        assertEquals(10, products.get(0).getQuantity());
        double value = manager.getInventoryValue();
        assertEquals(250.0, value, 0.0001);
    }

    @Test
    void testEdgeCases() {
        // Zero quantity add
        manager.addProduct("B009", "Zero Book", "BOOK", 20.0, 0);
        assertEquals(0, manager.getLowStockProducts(0).get(0).getQuantity());
        // Zero quantity sale
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        manager.sellProduct("B009", 0, "NONE");
        String output = out.toString();
        System.setOut(System.out);
        assertTrue(output.contains("Insufficient stock"));
    }
}