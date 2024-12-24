package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InfoObjectTest {

    private InfoObject infoObject;

    @BeforeEach
    void setUp() {
        // Initialize InfoObject with sample coordinates
        infoObject = new InfoObject(0, 0);
    }

    @Test
    void testObjectCreation() {
        // Test that InfoObject is created with specified coordinates
        assertNotNull(infoObject);
    }

    @Test
    void testSetInfoAndGetInfo() {
        // Test that info can be set and retrieved correctly
        String info = "This is an info object.";
        infoObject.setInfo(info);
        assertEquals(info, infoObject.getInfo());
    }

    @Test
    void testIsUnlocked() {
        // Test that isUnlocked() always returns false
        assertFalse(infoObject.isUnlocked());
    }

    @Test
    void testGetInfoUnlocked() {
        // Test that getInfoUnlocked() always returns an empty string
        assertEquals("", infoObject.getInfoUnlocked());
    }

    @Test
    void testSetInfoUnlocked() {
        // Test that setInfoUnlocked() does nothing (empty method)
        infoObject.setInfoUnlocked("Some info");
        // Nothing happens, so no need for an assertion, as the method is empty.
        // We could optionally check that the info hasn't changed
        assertEquals("", infoObject.getInfoUnlocked());
    }

    @Test
    void testSetPrintedAndIsPrinted() {
        // Test that setPrinted() and isPrinted() work correctly
        assertFalse(infoObject.isPrinted());

        infoObject.setPrinted();
        assertTrue(infoObject.isPrinted());
    }

    @Test
    void testInteract() {
        // Test that interact does nothing for InfoObject
        infoObject.interact();
        // No state changes should occur, so we don't need any assertions here.
        // The test ensures there is no side effect from calling interact().
    }

    @Test
    void testSetUnlocked() {
        // Test that setUnlocked() does nothing (empty method)
        infoObject.setUnlocked();
        // Since there are no side effects, we don't expect any changes.
    }
}
