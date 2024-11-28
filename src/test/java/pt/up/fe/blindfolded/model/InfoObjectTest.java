package pt.up.fe.blindfolded.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InfoObjectTest {

    private InfoObject infoObject;

    @BeforeEach
    void setUp() {
        // Create an InfoObject with specific parameters
        infoObject = new InfoObject(10, 20, "Magic Stone", "A stone with magical properties.");
    }

    @Test
    void testInfoObjectInitialization() {
        // Assert that the coordinates are correct
        assertEquals(10, infoObject.getX());
        assertEquals(20, infoObject.getY());

        // Assert that the name is set correctly
        assertEquals("Magic Stone", infoObject.getName());

        // Assert that the lore is set correctly
        assertEquals("A stone with magical properties.", infoObject.getLore());
    }

    @Test
    void testLoreSetterGetter() {
        // Set a new lore for the InfoObject
        infoObject.setLore("A stone that grants wishes.");

        // Assert that the lore has been updated correctly
        assertEquals("A stone that grants wishes.", infoObject.getLore());
    }

}
