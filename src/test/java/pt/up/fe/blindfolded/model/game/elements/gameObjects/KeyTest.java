package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class KeyTest {

    private Key key;

    @BeforeEach
    void setUp() {
        // Initialize Key with a sample link character
        key = new Key(0, 0, 'A');
    }

    @Test
    void testKeyCreation() {
        // Test that a Key object can be created with a specified link character
        assertNotNull(key);
        assertEquals('A', key.getLink());
    }

    @Test
    void testSetInfoAndGetInfo() {
        // Test the setInfo and getInfo methods
        String info = "This is a key";
        key.setInfo(info);
        assertEquals(info, key.getInfo());
    }

    @Test
    void testIsUnlockedAndSetUnlocked() {
        // Test that a Key is initially locked
        assertFalse(key.isUnlocked());

        // Test unlocking the Key
        key.setUnlocked();
        assertTrue(key.isUnlocked());

        // Test locking the Key
        key.setLocked();
        assertFalse(key.isUnlocked());
    }

    @Test
    void testInteract() {
        // Test that interacting with the Key unlocks it
        key.interact();
        assertTrue(key.isUnlocked());

        // Test that interacting with the Key again does not change the unlocked status
        key.interact();
        assertTrue(key.isUnlocked());
    }

    @Test
    void testSetPrintedAndIsPrinted() {
        // Test that the printed status is set correctly
        assertFalse(key.isPrinted());

        // Test setting the printed status to true
        key.setPrinted();
        assertTrue(key.isPrinted());
    }

    @Test
    void testSetInfoUnlockedAndGetInfoUnlocked() {
        // Test the setInfoUnlocked and getInfoUnlocked methods
        String infoUnlocked = "This key has been unlocked";
        key.setInfoUnlocked(infoUnlocked);
        assertEquals(infoUnlocked, key.getInfoUnlocked());
    }
}
