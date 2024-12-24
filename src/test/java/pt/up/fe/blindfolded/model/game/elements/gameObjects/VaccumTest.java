package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VaccumTest {

    private Vaccum vaccum;

    @BeforeEach
    void setUp() {
        // Create a new Vaccum object before each test
        vaccum = new Vaccum(1, 2, 'V');
    }

    @Test
    void testInitialState() {
        // Test initial state of the vaccum
        assertEquals(1, vaccum.getX());
        assertEquals(2, vaccum.getY());
        assertEquals('V', vaccum.getLink());
        assertFalse(vaccum.isUnlocked());  // Initially, it should be locked
    }

    @Test
    void testSetAndGetInfo() {
        // Test setting and getting info for the vaccum
        vaccum.setInfo("A powerful vaccum cleaner");
        assertEquals("A powerful vaccum cleaner", vaccum.getInfo());
    }

    @Test
    void testSetAndGetInfoUnlocked() {
        // Test setting and getting info for the unlocked state
        vaccum.setInfoUnlocked("Vaccum is now unlocked");
        assertEquals("Vaccum is now unlocked", vaccum.getInfoUnlocked());
    }

    @Test
    void testSetUnlocked() {
        // Test unlocking the vaccum
        vaccum.setUnlocked();
        assertTrue(vaccum.isUnlocked());
    }

    @Test
    void testSetLocked() {
        // Test locking the vaccum
        vaccum.setLocked();
        assertFalse(vaccum.isUnlocked());
    }

    @Test
    void testInteractUnlock() {
        // Test interacting with the vaccum to unlock it
        vaccum.interact();
        assertTrue(vaccum.isUnlocked());
    }

    @Test
    void testInteractWhenAlreadyUnlocked() {
        // Test interacting with the vaccum when it's already unlocked
        vaccum.setUnlocked(); // Make it unlocked first
        vaccum.interact(); // Try interacting again
        assertTrue(vaccum.isUnlocked()); // It should still be unlocked
    }

    @Test
    void testIsPrinted() {
        // Test if the vaccum is printed
        assertFalse(vaccum.isPrinted());
        vaccum.setPrinted();
        assertTrue(vaccum.isPrinted());
    }
}
