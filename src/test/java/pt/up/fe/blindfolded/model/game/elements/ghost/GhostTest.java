package pt.up.fe.blindfolded.model.game.elements.ghost;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GhostTest {

    @Test
    void testGhostInitialization() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Test that the ghost is initialized with the correct default state
        assertNotNull(ghost);
        assertEquals(GhostDirection.LEFT, ghost.getDirection());
        assertNotNull(ghost.getState());
        assertTrue(ghost.getState() instanceof AliveState);
        assertFalse(ghost.isFullyVanished());
    }

    @Test
    void testSetPathBounds() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Set the path bounds for the ghost
        ghost.setPathBounds(1, 10, 1, 10);

        // Test if the path bounds are set correctly
        assertEquals(1, ghost.getLeftBound());
        assertEquals(10, ghost.getRightBound());
        assertEquals(1, ghost.getUpperBound());
        assertEquals(10, ghost.getLowerBound());
    }

    @Test
    void testGhostStateChange() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Set the ghost state to VanishingState
        ghost.setState(new VanishingState(GhostDirection.RIGHT));

        // Test that the ghost's state is correctly updated
        assertNotNull(ghost.getState());
        assertTrue(ghost.getState() instanceof VanishingState);
    }

    @Test
    void testGhostDirectionChange() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Change the ghost's direction to RIGHT
        ghost.setDirection(GhostDirection.RIGHT);

        // Test that the ghost's direction is updated correctly
        assertEquals(GhostDirection.RIGHT, ghost.getDirection());
    }

    @Test
    void testGhostMovementFlags() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Set movement flags
        ghost.setMovingRight(true);
        ghost.setMovingUp(false);

        // Test that the movement flags are correctly set
        assertTrue(ghost.isMovingRight());
        assertFalse(ghost.isMovingUp());
    }

    @Test
    void testGhostVanishingState() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Initially, the ghost should not be fully vanished
        assertFalse(ghost.isFullyVanished());

        // Set the ghost to be fully vanished
        ghost.setFullyVanished(true);

        // Test that the ghost is fully vanished
        assertTrue(ghost.isFullyVanished());
    }

    @Test
    void testSetupGhostPath() {
        // Create a new Ghost object at position (5, 5)
        Ghost ghost = new Ghost(5, 5);

        // Setup path bounds using the static method
        Ghost.setupGhostPath(ghost, 0, 15, 0, 15);

        // Test if the path bounds were set correctly
        assertEquals(0, ghost.getLeftBound());
        assertEquals(15, ghost.getRightBound());
        assertEquals(0, ghost.getUpperBound());
        assertEquals(15, ghost.getLowerBound());
    }
}
