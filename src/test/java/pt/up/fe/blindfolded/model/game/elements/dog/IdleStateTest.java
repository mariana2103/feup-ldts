package pt.up.fe.blindfolded.model.game.elements.dog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IdleStateTest {

    @Test
    void testIdleStateInitialization() {
        // Create a new DogDirection (assuming it's an enum with at least LEFT or RIGHT)
        DogDirection direction = DogDirection.LEFT;

        // Create a new IdleState with the given direction
        IdleState idleState = new IdleState(direction);

        // Test that the IdleState is properly initialized
        assertNotNull(idleState);
        assertEquals(direction, idleState.getDirection());
    }

    @Test
    void testIdleStateInheritsFromDogState() {
        // Create a new DogDirection (assuming it's an enum with at least LEFT or RIGHT)
        DogDirection direction = DogDirection.RIGHT;

        // Create a new IdleState with the given direction
        IdleState idleState = new IdleState(direction);

        // Test that IdleState is a subclass of DogState
        assertTrue(idleState instanceof DogState);

        // Test that the direction is correctly inherited from the DogState class
        assertEquals(direction, idleState.getDirection());
    }
}
