package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShovelTest {

    private Shovel shovel;

    @BeforeEach
    void setUp() {
        // Create a new Shovel object before each test
        shovel = new Shovel(1, 2, 'A');
    }

    @Test
    void testInitialState() {
        // Test initial state of the shovel
        assertEquals(1, shovel.getX());
        assertEquals(2, shovel.getY());
        assertEquals('A', shovel.getLink());
        assertFalse(shovel.isUnlocked());  // Initially, it should be locked
    }

    @Test
    void testSetAndGetInfo() {
        // Test setting and getting info for the shovel
        shovel.setInfo("A shiny shovel");
        assertEquals("A shiny shovel", shovel.getInfo());
    }

    @Test
    void testSetAndGetInfoUnlocked() {
        // Test setting and getting info for the unlocked state
        shovel.setInfoUnlocked("Shovel is now unlocked");
        assertEquals("Shovel is now unlocked", shovel.getInfoUnlocked());
    }

    @Test
    void testSetUnlocked() {
        // Test unlocking the shovel
        shovel.setUnlocked();
        assertTrue(shovel.isUnlocked());
    }

    @Test
    void testSetLocked() {
        // Test locking the shovel
        shovel.setLocked();
        assertFalse(shovel.isUnlocked());
    }

    @Test
    void testInteractUnlock() {
        // Test interacting with the shovel to unlock it
        shovel.interact();
        assertTrue(shovel.isUnlocked());
    }

    @Test
    void testInteractWhenAlreadyUnlocked() {
        // Test interacting with the shovel when it's already unlocked
        shovel.setUnlocked(); // Make it unlocked first
        shovel.interact(); // Try interacting again
        assertTrue(shovel.isUnlocked()); // It should still be unlocked
    }

    @Test
    void testIsPrinted() {
        // Test if the shovel is printed
        assertFalse(shovel.isPrinted());
        shovel.setPrinted();
        assertTrue(shovel.isPrinted());
    }
}
