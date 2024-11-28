package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameObjectTest {

    private GameObject gameObject;

    @BeforeEach
    void setUp() {
        // Create a new GameObject with x, y, and name for each test
        gameObject = new GameObject(10, 20, "TestObject");
    }

    @Test
    void testConstructor() {
        // Test that the constructor initializes the position and name correctly
        assertNotNull(gameObject);
        assertEquals(10, gameObject.getX());
        assertEquals(20, gameObject.getY());
        assertEquals("TestObject", gameObject.getName());
    }

    @Test
    void testGetName() {
        // Test the getter for name
        assertEquals("TestObject", gameObject.getName());
    }

    @Test
    void testInteract() {
        // Test the interact method (currently does nothing, but ensures no exceptions)
        gameObject.activate(); // No assert here, just checking no exceptions
    }
}

