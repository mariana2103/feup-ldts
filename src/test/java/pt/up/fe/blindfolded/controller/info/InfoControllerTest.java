package pt.up.fe.blindfolded.controller.info;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.model.game.room.RoomRender;
import pt.up.fe.blindfolded.states.GamePlayState;
import pt.up.fe.blindfolded.states.QuestionaireState;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class InfoControllerTest {

    @Mock
    private Game game;

    @Mock
    private Info info;

    @Mock
    private RoomRender roomRender;

    @Mock
    private SpriteLoader spriteLoader;

    @Mock
    private Room room;  // Mock the Room class

    @InjectMocks
    private InfoController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Mock game.getSpriteLoader() to return the spriteLoader mock
        when(game.getSpriteLoader()).thenReturn(spriteLoader);
    }

    @Test
    public void testStepSelectAction() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = LanternaGUI.ACTION.SELECT; // Simulate SELECT action
        long time = 1000L;

        // Mock behavior for RoomRender to create a Room (not RoomRender itself)
        when(roomRender.createRoom()).thenReturn(room);

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify game.setState is called with a new GamePlayState
        verify(game, times(1)).setState(any(GamePlayState.class));
    }

    @Test
    public void testStepInteractAction() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = LanternaGUI.ACTION.INTERACT; // Simulate INTERACT action
        long time = 1000L;

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify game.setState is called with a new QuestionaireState
        verify(game, times(1)).setState(any(QuestionaireState.class));
    }

    @Test
    public void testStepNoAction() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = null; // Simulate no action
        long time = 1000L;

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify no interactions occur when no action is provided
        verifyNoInteractions(game);
        verifyNoInteractions(info);
    }


    @Test
    public void testStepMultipleActions() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION[] actions = {LanternaGUI.ACTION.SELECT, LanternaGUI.ACTION.INTERACT};
        long time = 1000L;

        // Act
        for (LanternaGUI.ACTION action : actions) {
            controller.step(game, action, time);
        }

        // Assert
        // Verify that both actions are correctly handled
        verify(game, times(1)).setState(any(GamePlayState.class));  // For SELECT
        verify(game, times(1)).setState(any(QuestionaireState.class)); // For INTERACT
    }
}
