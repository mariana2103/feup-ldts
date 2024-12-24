package pt.up.fe.blindfolded.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.game.GhostController;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.ghost.GhostDirection;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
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
    void testMoveGhost_ShouldNotMoveToInvalidPosition() {
        Position nextPosition = new Position(6, 5);

        // Simulate invalid position (blocked)
        when(mockRoom.isEmpty(nextPosition)).thenReturn(false);  // Invalid position

        ghostController.moveGhost(mockGhost, nextPosition);

        // Verify that the ghost's position was not updated
        verify(mockGhost, times(0)).setPosition(nextPosition);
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
