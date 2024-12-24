package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class LockTest {

    private Lock lock;
    private Key key;

    @BeforeEach
    void setUp() {
        // Initialize Lock and Key with sample data
        lock = new Lock(0, 0, 'L');
        key = new Key(0, 0, 'L');
    }

    @Test
    void testLockCreation() {
        // Test that a Lock object can be created with a specified link character
        assertNotNull(lock);
        assertEquals('L', lock.getLink());
    }

    @Test
    void testSetInfoAndGetInfo() {
        // Test the setInfo and getInfo methods
        String info = "This is a lock";
        lock.setInfo(info);
        assertEquals(info, lock.getInfo());
    }

    @Test
    void testIsUnlockedAndSetUnlocked() {
        // Test that a Lock is initially locked
        assertFalse(lock.isUnlocked());

        // Test unlocking the Lock
        lock.setUnlocked();
        assertTrue(lock.isUnlocked());
    }

    @Test
    void testInteractWithMatchingKey() {
        // Test that the lock can be unlocked by a key with matching link
        lock.interact(Arrays.asList(key));
        assertTrue(lock.isUnlocked());
    }

    @Test
    void testInteractWithNonMatchingKey() {
        // Test that the lock remains locked when the key's link does not match
        Key anotherKey = new Key(0, 0, 'X');
        lock.interact(Arrays.asList(anotherKey));
        assertFalse(lock.isUnlocked());
    }

    @Test
    void testInteractWithNoKey() {
        // Test that the lock remains locked when no key is in the inventory
        lock.interact(Arrays.asList());
        assertFalse(lock.isUnlocked());
    }

    @Test
    void testSetPrintedAndIsPrinted() {
        // Test that the printed status is set correctly
        assertFalse(lock.isPrinted());

        // Test setting the printed status to true
        lock.setPrinted();
        assertTrue(lock.isPrinted());
    }

    @Test
    void testSetInfoUnlockedAndGetInfoUnlocked() {
        // Test the setInfoUnlocked and getInfoUnlocked methods
        String infoUnlocked = "This lock has been unlocked";
        lock.setInfoUnlocked(infoUnlocked);
        assertEquals(infoUnlocked, lock.getInfoUnlocked());
    }
}
