package pt.up.fe.blindfolded.model.game.elements.winston;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IdleStateTest {

    private Winston winston;
    private IdleState idleState;

    @BeforeEach
    void setUp() {
        // Set up Winston and set its initial state to IdleState
        winston = new Winston(0, 0);
        idleState = new IdleState(WinstonDirection.LEFT);
        winston.setState(idleState);
    }

    @Test
    void testWinstonStateIsIdle() {
        // Ensure Winston's state is IdleState
        assertInstanceOf(IdleState.class, winston.getState(), "Winston should be in IdleState");
    }

    @Test
    void testSetIdleState() {
        // Set Winston's state to IdleState and check if it's correctly set
        winston.setState(idleState);
        assertInstanceOf(IdleState.class, winston.getState(), "Winston should be in IdleState after state change");
    }

    @Test
    void testStateTransitionToOtherState() {
        // Test the transition to another state (e.g., WalkingState)
        WalkingState walkingState = new WalkingState(WinstonDirection.RIGHT);
        winston.setState(walkingState);
        assertInstanceOf(WalkingState.class, winston.getState(), "Winston should transition to WalkingState");
    }

}
