package pt.up.fe.blindfolded.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.game.GhostController;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.ghost.GhostDirection;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GhostControllerTest {

    private GhostController ghostController;
    private Room mockRoom;
    private Game mockGame;
    private GUI.ACTION mockAction;
    private Ghost mockGhost;
    private Position mockPosition;
    private Winston mockWinston;

    @BeforeEach
    void setUp() {
        mockRoom = mock(Room.class);
        mockGame = mock(Game.class);
        mockAction = mock(GUI.ACTION.class);
        mockGhost = mock(Ghost.class);
        mockPosition = mock(Position.class);
        mockWinston = mock(Winston.class);

        // Mock room and ghost behavior
        when(mockRoom.getGhost()).thenReturn(Collections.singletonList(mockGhost));
        when(mockRoom.getWinston()).thenReturn(mockWinston);
        when(mockGhost.getPosition()).thenReturn(mockPosition);

        ghostController = new GhostController(mockRoom);
    }

    @Test
    void testCalculateNextPosition_ShouldCalculateValidPosition() {
        Position center = new Position(5, 5);
        Position nextPosition = new Position(6, 5); // Calculated position

        when(mockGhost.getPosition()).thenReturn(center);
        when(mockRoom.isEmpty(nextPosition)).thenReturn(true);  // Valid position

        Position calculatedPos = ghostController.calculateNextPosition(mockGhost);

        assertEquals(nextPosition, calculatedPos);
    }

    @Test
    void testCalculateNextPosition_ShouldTryDifferentAnglesIfBlocked() {
        Position center = new Position(5, 5);
        Position blockedPosition = new Position(6, 5);
        Position newPosition = new Position(5, 6); // New position after 90-degree turn

        // Mock behaviors
        when(mockGhost.getPosition()).thenReturn(center);
        when(mockRoom.isEmpty(blockedPosition)).thenReturn(false);  // Blocked position
        when(mockRoom.isEmpty(newPosition)).thenReturn(true);  // Valid position after turning

        Position calculatedPos = ghostController.calculateNextPosition(mockGhost);

        assertEquals(newPosition, calculatedPos);
    }

    @Test
    void testMoveGhost_ShouldMoveToValidPosition() {
        Position nextPosition = new Position(6, 5);

        when(mockRoom.isEmpty(nextPosition)).thenReturn(true);  // Valid position
        when(mockRoom.getWinston().getPosition()).thenReturn(new Position(6, 5));  // Winston at same position

        ghostController.moveGhost(mockGhost, nextPosition);

        // Verify that ghost position is updated and Winston's velocity is decreased
        verify(mockGhost).setPosition(nextPosition);
        verify(mockWinston).decreaseVelocity();
    }

    @Test
    void testMoveGhost_ShouldNotMoveToInvalidPosition() {
        Position nextPosition = new Position(6, 5);

        // Simulate invalid position (blocked)
        when(mockRoom.isEmpty(nextPosition)).thenReturn(false);  // Invalid position

        ghostController.moveGhost(mockGhost, nextPosition);

        // Verify that the ghost's position was not updated
        verify(mockGhost, times(0)).setPosition(nextPosition);
    }

    @Test
    void testStep_ShouldMoveGhostOnlyIfTimePassed() throws IOException {
        long currentTime = System.currentTimeMillis();
        long lastMovementTime = currentTime - 300;  // Time passed > 250ms

        // Set up the lastMovement time and mock behavior
        ghostController = spy(new GhostController(mockRoom));
        doReturn(lastMovementTime).when(ghostController).getLastMovement();
        when(mockRoom.getGhost()).thenReturn(Collections.singletonList(mockGhost));

        ghostController.step(mockGame, mockAction, currentTime);

        // Verify that moveGhost was called for the ghost after time condition is met
        verify(ghostController).moveGhost(mockGhost, mockPosition);
    }

    @Test
    void testStep_ShouldNotMoveGhostIfTimeNotPassed() throws IOException {
        long currentTime = System.currentTimeMillis();
        long lastMovementTime = currentTime - 100;  // Time passed < 250ms

        // Set up the lastMovement time and mock behavior
        ghostController = spy(new GhostController(mockRoom));
        doReturn(lastMovementTime).when(ghostController).getLastMovement();
        when(mockRoom.getGhost()).thenReturn(Collections.singletonList(mockGhost));

        ghostController.step(mockGame, mockAction, currentTime);

        // Verify that moveGhost was not called since time has not passed
        verify(ghostController, times(0)).moveGhost(mockGhost, mockPosition);
    }

    @Test
    void testUpdateGhostDirection_ShouldUpdateDirection() {
        Position currentPos = new Position(5, 5);
        Position nextPos = new Position(6, 5); // Moving right

        when(mockGhost.getPosition()).thenReturn(currentPos);

        ghostController.updateGhostDirection(mockGhost, currentPos, nextPos);

        // Verify that ghost direction is set to RIGHT
        verify(mockGhost).setDirection(GhostDirection.RIGHT);
    }
}
