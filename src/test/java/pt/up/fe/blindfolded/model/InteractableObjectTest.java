package pt.up.fe.blindfolded.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InteractableObjectTest {

    private InteractableObject interactableObject;

    @BeforeEach
    void setUp() {
        // Create an InteractableObject with initial coordinates and a name
        interactableObject = new InteractableObject(1, 2, "Random");
    }

    @Test
    void testInitialization() {
        // Verify the initial position and name
        assertEquals(1, interactableObject.getX());
        assertEquals(2, interactableObject.getY());
        assertEquals("Random", interactableObject.getName());
    }

    // Additional tests can be added if more behavior is implemented for InteractableObject
}
