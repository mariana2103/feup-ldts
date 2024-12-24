package pt.up.fe.blindfolded.model.lore;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InfoTest {

    @Test
    void testSetAndGetLore() {
        // Create an instance of Info
        Info info = new Info();

        // Set a lore value
        String lore = "This is a test lore";
        info.setLore(lore);

        // Get the lore value and verify it matches the expected value
        assertEquals(lore, info.getLore(), "The lore should match the set value.");
    }

    @Test
    void testGetLoreWhenNotSet() {
        // Create an instance of Info without setting lore
        Info info = new Info();

        // Get the lore value and verify it is null initially
        assertNull(info.getLore(), "The lore should be null when it has not been set.");
    }

    @Test
    void testSetLoreToNull() {
        // Create an instance of Info and set lore to null
        Info info = new Info();
        info.setLore(null);

        // Verify that the lore is now null
        assertNull(info.getLore(), "The lore should be null after setting it to null.");
    }

    @Test
    void testSetLoreEmptyString() {
        // Create an instance of Info and set lore to an empty string
        Info info = new Info();
        info.setLore("");

        // Verify that the lore is now an empty string
        assertEquals("", info.getLore(), "The lore should be an empty string.");
    }
}
