package pt.up.fe.blindfolded.model.game.elements.winston;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WalkingStateTest {

    private Winston winston;
    private WalkingState walkingState;

    @BeforeEach
    void setUp() {
        // Set up Winston and set its initial state to WalkingState
        winston = new Winston(0, 0);
        walkingState = new WalkingState(WinstonDirection.RIGHT);
        winston.setState(walkingState);
    }

    @Test
    void testWinstonStateIsWalking() {
        // Ensure Winston's state is WalkingState
        assertTrue(winston.getState() instanceof WalkingState, "Winston should be in WalkingState");
    }

    @Test
    void testSetWalkingState() {
        // Set Winston's state to WalkingState and check if it's correctly set
        winston.setState(walkingState);
        assertInstanceOf(WalkingState.class, winston.getState(), "Winston should be in WalkingState after state change");
    }

    @Test
    void testStateTransitionToIdleState() {
        // Test the transition to IdleState from WalkingState
        IdleState idleState = new IdleState(WinstonDirection.LEFT);
        winston.setState(idleState);
        assertInstanceOf(IdleState.class, winston.getState(), "Winston should transition to IdleState");
    }
}

