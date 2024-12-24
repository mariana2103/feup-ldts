package pt.up.fe.blindfolded.model.game.elements.winston;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Key;
import pt.up.fe.blindfolded.model.Position;

import java.util.List;

class WinstonTest {

    private Winston winston;

    @BeforeEach
    void setUp() {
        winston = new Winston(5, 5);  // Initialize Winston at position (5, 5)
    }

    @Test
    void testInitialState() {
        // Test that Winston's initial state is IdleState
        assertInstanceOf(IdleState.class, winston.getState(), "Winston should be in IdleState initially");
    }

    @Test
    void testInitialDirection() {
        // Test that Winston's initial direction is UP
        assertEquals(WinstonDirection.UP, winston.getCurrentDirection(), "Winston's initial direction should be UP");
    }

    @Test
    void testSetState() {
        // Test setting Winston's state
        WinstonState walkingState = new WalkingState(WinstonDirection.LEFT);
        winston.setState(walkingState);
        assertInstanceOf(WalkingState.class, winston.getState(), "Winston should transition to WalkingState");
    }

    @Test
    void testSetDirection() {
        // Test changing Winston's direction
        winston.setDirection(WinstonDirection.RIGHT);
        assertEquals(WinstonDirection.RIGHT, winston.getCurrentDirection(), "Winston's direction should be RIGHT after setting");
    }

    @Test
    void testVelocity() {
        // Test Winston's velocity management
        winston.setVelocity(5);
        assertEquals(5, winston.getVelocity(), "Winston's velocity should be 5");

        winston.decreaseVelocity();
        assertEquals(4, winston.getVelocity(), "Winston's velocity should be decreased to 4");

        winston.increaseVelocity();
        assertEquals(5, winston.getVelocity(), "Winston's velocity should be increased to 5");
    }

    @Test
    void testInteractableState() {
        // Test Winston's interactable state
        winston.setInteractable();
        assertTrue(winston.isInteractable(), "Winston should be interactable after being set interactable");

        winston.setNotInteractable();
        assertFalse(winston.isInteractable(), "Winston should not be interactable after being set non-interactable");
    }

    @Test
    void testInventory() {
        // Test adding and getting items from inventory
        GameObject key = new Key(1, 1, 'A');
        winston.addInventory(key);
        List<GameObject> inventory = winston.getInventory();

        assertTrue(inventory.contains(key), "Winston's inventory should contain the added key");
    }

    @Test
    void testPositionReversal() {
        // Initialize Winston's position
        winston.setPosition(new Position(3, 5)); // Assuming this setter is implemented
        Position initialPosition = winston.getPosition();
        int width = 10;
        int height = 10;

        // Reverse position based on the RIGHT direction
        winston.reversePosition(GUI.ACTION.RIGHT, initialPosition, width, height);
        Position newPosition = winston.getPosition();

        // Validate the new X position
        assertEquals(width - initialPosition.getX(), newPosition.getX(),
                "Winston's X position should be reversed based on the width");
        // Validate Y remains unchanged
        assertEquals(initialPosition.getY(), newPosition.getY(),
                "Winston's Y position should remain unchanged after reversing for RIGHT");
    }


    @Test
    void testInfoManagement() {
        // Test Winston's information management methods
        winston.setInformation("Some info");
        assertEquals("Some info", winston.getInformation(), "Winston's information should be correctly set");

        winston.setNoInformation();
        assertNull(winston.getInformation(), "Winston's information should be null after calling setNoInformation");
    }


}
