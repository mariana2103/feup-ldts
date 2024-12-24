package pt.up.fe.blindfolded.model.game.elements.ghost;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AliveStateTest {

    @Test
    void testAliveStateInitialization() {
        // Create a mock or a test instance of GhostDirection
        GhostDirection direction = GhostDirection.LEFT;  // Assuming GhostDirection is an enum
        AliveState aliveState = new AliveState(direction);

        // Assert that the state is correctly initialized with the direction
        assertNotNull(aliveState);
        assertEquals(direction, aliveState.getDirection());  // Assuming getDirection() exists
    }


    // Other tests can be written based on the functionality of AliveState.
}
