package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LeashTest {

    private Leash leash;

    @BeforeEach
    void setUp() {
        // Initialize Leash with a sample link character
        leash = new Leash(0, 0, 'L');
    }

    @Test
    void testLeashCreation() {
        // Test that a Leash object can be created with a specified link character
        assertNotNull(leash);
        assertEquals('L', leash.getLink());
    }

    @Test
    void testSetInfoAndGetInfo() {
        // Test the setInfo and getInfo methods
        String info = "This is a leash";
        leash.setInfo(info);
        assertEquals(info, leash.getInfo());
    }

    @Test
    void testIsUnlockedAndSetUnlocked() {
        // Test that a Leash is initially locked
        assertFalse(leash.isUnlocked());

        // Test unlocking the Leash
        leash.setUnlocked();
        assertTrue(leash.isUnlocked());

        // Test locking the Leash
        leash.setLocked();
        assertFalse(leash.isUnlocked());
    }

    @Test
    void testInteract() {
        // Test that interacting with the Leash unlocks it
        leash.interact();
        assertTrue(leash.isUnlocked());

        // Test that interacting with the Leash again does not change the unlocked status
        leash.interact();
        assertTrue(leash.isUnlocked());
    }

    @Test
    void testSetPrintedAndIsPrinted() {
        // Test that the printed status is set correctly
        assertFalse(leash.isPrinted());

        // Test setting the printed status to true
        leash.setPrinted();
        assertTrue(leash.isPrinted());
    }

    @Test
    void testSetInfoUnlockedAndGetInfoUnlocked() {
        // Test the setInfoUnlocked and getInfoUnlocked methods
        String infoUnlocked = "This leash has been unlocked";
        leash.setInfoUnlocked(infoUnlocked);
        assertEquals(infoUnlocked, leash.getInfoUnlocked());
    }
}
