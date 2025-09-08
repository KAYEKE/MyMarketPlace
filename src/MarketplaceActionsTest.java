import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class MarketplaceActionsTest {

    private Seller seller;

    // For capturing console output during viewProducts()
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        seller = new Seller("testSeller", "password");
        // Redirect System.out to capture outputs
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        seller = null;
        // Restore original System.out
        System.setOut(originalOut);
    }

    @Test
    void addProduct() {
        seller.addProduct("Laptop", 999.99);
        seller.addProduct("Phone", 499.99);

        // After adding products, viewProducts should list them
        seller.viewProducts();

        String output = outContent.toString();

        assertTrue(output.contains("Laptop - $999.99"), "Output should contain Laptop product");
        assertTrue(output.contains("Phone - $499.99"), "Output should contain Phone product");
    }

    @Test
    void viewProducts_NoProducts() {
        seller.viewProducts();

        String output = outContent.toString().trim();
        assertEquals("No products available.", output, "Output should indicate no products");
    }
}