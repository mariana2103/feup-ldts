package pt.up.fe.blindfolded.model.game.elements.dog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WalkingStateTest {

    @Test
    void testWalkingStateInitialization() {
        // Create a new DogDirection (assuming it's an enum with at least LEFT or RIGHT)
        DogDirection direction = DogDirection.RIGHT;

        // Create a new WalkingState with the given direction
        WalkingState walkingState = new WalkingState(direction);

        // Test that the WalkingState is properly initialized
        assertNotNull(walkingState);
        assertEquals(direction, walkingState.getDirection());
    }

    @Test
    void testWalkingStateInheritsFromDogState() {
        // Create a new DogDirection (assuming it's an enum with at least LEFT or RIGHT)
        DogDirection direction = DogDirection.LEFT;

        // Create a new WalkingState with the given direction
        WalkingState walkingState = new WalkingState(direction);

        // Test that WalkingState is a subclass of DogState
        assertTrue(walkingState instanceof DogState);

        // Test that the direction is correctly inherited from the DogState class
        assertEquals(direction, walkingState.getDirection());
    }
}
