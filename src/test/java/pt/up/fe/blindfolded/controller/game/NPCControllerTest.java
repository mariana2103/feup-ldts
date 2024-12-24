import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.game.NPCController;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import static org.mockito.Mockito.*;

class NPCControllerTest {

    private NPCController npcController;
    private Room mockRoom;
    private Game mockGame;
    private GUI.ACTION mockAction;
    private NPC mockNPC;
    private Position mockPosition;
    private Winston mockWinston;

    @BeforeEach
    void setUp() {
        mockRoom = mock(Room.class);
        mockGame = mock(Game.class);
        mockAction = mock(GUI.ACTION.class);
        mockNPC = mock(NPC.class);
        mockPosition = mock(Position.class);
        mockWinston = mock(Winston.class);

        // Mock NPC and Room
        when(mockRoom.getNPCs()).thenReturn(Arrays.asList(mockNPC));
        when(mockRoom.getWinston()).thenReturn(mockWinston);
        when(mockNPC.getPosition()).thenReturn(mockPosition);

        npcController = new NPCController(mockRoom);
    }

    @Test
    void testMoveNPC_ShouldMoveToValidPosition() {
        // Simulate a random valid position
        Position randomValidPosition = new Position(5, 5);
        when(mockRoom.isEmpty(randomValidPosition)).thenReturn(true);  // Position is valid

        npcController.moveNPC(mockNPC, randomValidPosition);

        // Verify that the NPC position is updated
        verify(mockNPC).setPosition(randomValidPosition);
    }

    @Test
    void testMoveNPC_ShouldNotMoveToOccupiedPosition() {
        // Simulate an invalid position (already occupied by something)
        Position invalidPosition = new Position(5, 5);
        when(mockRoom.isEmpty(invalidPosition)).thenReturn(false);  // Position is not valid

        npcController.moveNPC(mockNPC, invalidPosition);

        // Verify that the position is not updated since it is occupied
        verify(mockNPC, times(0)).setPosition(invalidPosition);
    }

    @Test
    void testMoveNPC_ShouldDecreaseWinstonVelocityWhenPositionMatches() {
        // Simulate the position where NPC and Winston match
        Position npcPosition = new Position(5, 5);
        when(mockRoom.isEmpty(npcPosition)).thenReturn(true);  // Valid position
        when(mockNPC.getPosition()).thenReturn(npcPosition);
        when(mockWinston.getPosition()).thenReturn(npcPosition);  // Winston at the same position

        npcController.moveNPC(mockNPC, npcPosition);

        // Verify Winston's velocity is decreased when the positions match
        verify(mockWinston).decreaseVelocity();
    }

    @Test
    void testStep_ShouldMoveNPCOnlyIfTimePassed() throws IOException {
        long currentTime = System.currentTimeMillis();
        long lastMovementTime = currentTime - 300;  // Time passed > 250ms

        // Set up the lastMovement time and mock behavior
        npcController = spy(new NPCController(mockRoom));
        doReturn(lastMovementTime).when(npcController).getLastMovement();
        when(mockRoom.getNPCs()).thenReturn(Collections.singletonList(mockNPC));

        npcController.step(mockGame, mockAction, currentTime);

        // Verify that moveNPC was called for the NPC after time condition is met
        verify(npcController).moveNPC(mockNPC, mockPosition);
    }

    @Test
    void testStep_ShouldNotMoveNPCIfTimeNotPassed() throws IOException {
        long currentTime = System.currentTimeMillis();
        long lastMovementTime = currentTime - 100;  // Time passed < 250ms

        // Set up the lastMovement time and mock behavior
        npcController = spy(new NPCController(mockRoom));
        doReturn(lastMovementTime).when(npcController).getLastMovement();
        when(mockRoom.getNPCs()).thenReturn(Collections.singletonList(mockNPC));

        npcController.step(mockGame, mockAction, currentTime);

        // Verify that moveNPC was not called since time has not passed
        verify(npcController, times(0)).moveNPC(mockNPC, mockPosition);
    }
}
