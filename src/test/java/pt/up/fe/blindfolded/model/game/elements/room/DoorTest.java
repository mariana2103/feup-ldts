package pt.up.fe.blindfolded.model.game.elements.room;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DoorTest {

    private Door validDoor1;
    private Door validDoor2;
    private Door invalidDoor;

    @BeforeEach
    void setUp() {
        // Creating valid doors
        validDoor1 = new Door(0, 0, '1');  // Middle garden
        validDoor2 = new Door(1, 1, '2');  // Left garden
    }

    @Test
    void testValidDoorCreation() {
        // Test valid door creation
        assertNotNull(validDoor1);
        assertNotNull(validDoor2);
    }

    @Test
    void testGetFileNameForValidDoor() {
        // Test getFileName method for valid doors
        assertEquals("middle_garden", validDoor1.getFileName());
        assertEquals("left_garden", validDoor2.getFileName());
    }

    @Test
    void testInvalidDoorCreation() {
        // Test that an IllegalArgumentException is thrown for invalid character
        assertThrows(IllegalArgumentException.class, () -> new Door(2, 2, 'X'));
    }

    @Test
    void testGetFileNameForInvalidDoor() {
        // Test for invalid door should never reach here as constructor will throw an exception
        try {
            invalidDoor = new Door(3, 3, 'X');
            fail("Expected IllegalArgumentException not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("No file mapped to the character: X", e.getMessage());
        }
    }
}

