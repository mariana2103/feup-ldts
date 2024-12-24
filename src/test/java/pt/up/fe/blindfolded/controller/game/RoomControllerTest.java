import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.game.RoomController;
import pt.up.fe.blindfolded.controller.game.WinstonController;
import pt.up.fe.blindfolded.controller.game.DogController;
import pt.up.fe.blindfolded.controller.game.GhostController;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.states.MenuState;

import java.awt.*;
import java.io.IOException;
import static org.mockito.Mockito.*;

class RoomControllerTest {

    private RoomController roomController;
    private Game mockGame;
    private LanternaGUI.ACTION mockAction;
    private Room mockRoom;
    private WinstonController mockWinstonController;
    private DogController mockDogController;
    private GhostController mockGhostController;

    @BeforeEach
    void setUp() {
        mockRoom = mock(Room.class);
        mockGame = mock(Game.class);
        mockAction = mock(LanternaGUI.ACTION.class);
        mockWinstonController = mock(WinstonController.class);
        mockDogController = mock(DogController.class);
        mockGhostController = mock(GhostController.class);

        // Mock RoomController setup
        roomController = new RoomController(mockRoom);
    }

    @Test
    void testStep_QUITAction_ShouldTransitionToMenuState() throws IOException, FontFormatException {
        // Simulate a QUIT action
        when(mockAction).thenReturn(LanternaGUI.ACTION.QUIT);

        roomController.step(mockGame, mockAction, 100L);

        // Verify that the game state changes to MenuState when QUIT action is triggered
        verify(mockGame).setState(any(MenuState.class));
    }

    @Test
    void testStep_OtherAction_ShouldCallStepOnAllControllers() throws IOException, FontFormatException {
        // Simulate a non-QUIT action
        when(mockAction).thenReturn(LanternaGUI.ACTION.UP); // example non-QUIT action

        roomController.step(mockGame, mockAction, 100L);

        // Verify that the step method of each controller is called
        verify(mockWinstonController).step(mockGame, mockAction, 100L);
        verify(mockDogController).step(mockGame, mockAction, 100L);
        verify(mockGhostController).step(mockGame, mockAction, 100L);
    }
}
