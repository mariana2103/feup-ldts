package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.game.RoomController;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.viewer.element.GameViewer;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class GamePlayStateTest {

    private GamePlayState gamePlayState;
    private ViewerManager mockViewerManager;

    @BeforeEach
    public void setUp() throws Exception {
        // Mock dependencies
        Room mockRoom = mock(Room.class);
        SpriteLoader mockSpriteLoader = mock(SpriteLoader.class);
        mockViewerManager = mock(ViewerManager.class);

        // Initialize GamePlayState object
        gamePlayState = new GamePlayState(mockRoom, mockSpriteLoader);

    }

    @Test
    public void testCreateStateViewer() {
        // Call createStateViewer method
        StateViewer<Room> stateViewer = gamePlayState.createStateViewer(mockViewerManager);

        // Verify that createStateViewer returns GameViewer
        assertNotNull(stateViewer, "StateViewer should not be null");
        assertInstanceOf(GameViewer.class, stateViewer, "StateViewer should be an instance of GameViewer");
    }

    @Test
    public void testGetController() {
        // Call getController method
        Controller<Room> controller = gamePlayState.getController();

        // Verify that getController returns RoomController
        assertNotNull(controller, "Controller should not be null");
        assertInstanceOf(RoomController.class, controller, "Controller should be an instance of RoomController");
    }
}

