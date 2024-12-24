package pt.up.fe.blindfolded.model.game.elements.ghost;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VanishingStateTest {

    @Test
    void testVanishingStateInitialization() {
        // Create a mock of GhostDirection
        GhostDirection direction = GhostDirection.UP;
        VanishingState vanishingState = new VanishingState(direction);

        // Assert that the state is correctly initialized with the direction
        assertNotNull(vanishingState);
        assertEquals(direction, vanishingState.getDirection());
    }

    // Other tests can be written based on the functionality of VanishingState.
}
