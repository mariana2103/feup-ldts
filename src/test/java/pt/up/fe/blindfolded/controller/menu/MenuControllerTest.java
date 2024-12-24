
package pt.up.fe.blindfolded.controller.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.states.InfoState;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class MenuControllerTest {

    @Mock
    private Game game;

    @Mock
    private Menu menu;

    @Mock
    private SpriteLoader spriteLoader;

    @InjectMocks
    private MenuController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Mock game.getSpriteLoader() to return the spriteLoader mock
        when(game.getSpriteLoader()).thenReturn(spriteLoader);
    }


    @Test
    public void testStepSelectActionWithNoSelection() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = LanternaGUI.ACTION.SELECT;
        long time = 1000L;

        // Mock behavior for no valid selection
        when(menu.isSelectedStart()).thenReturn(false);
        when(menu.isSelectedExit()).thenReturn(false);

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify no state change occurs
        verify(game, never()).setState(any());
    }

    @Test
    public void testStepUpBoundaryAction() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = LanternaGUI.ACTION.UP;
        long time = 1000L;

        // Mock menu behavior for boundary conditions
        doNothing().when(menu).previousEntry();

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify the correct menu method is called
        verify(menu, times(1)).previousEntry();
    }

    @Test
    public void testStepDownBoundaryAction() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION action = LanternaGUI.ACTION.DOWN;
        long time = 1000L;

        // Mock menu behavior for boundary conditions
        doNothing().when(menu).nextEntry();

        // Act
        controller.step(game, action, time);

        // Assert
        // Verify the correct menu method is called
        verify(menu, times(1)).nextEntry();
    }

    @Test
    public void testMultipleActionsSequence() throws IOException, FontFormatException {
        // Arrange
        LanternaGUI.ACTION[] actions = {LanternaGUI.ACTION.UP, LanternaGUI.ACTION.DOWN, LanternaGUI.ACTION.SELECT};
        long time = 1000L;

        // Mock behavior
        when(menu.isSelectedStart()).thenReturn(true);
        when(menu.isSelectedExit()).thenReturn(false);

        // Act
        for (LanternaGUI.ACTION action : actions) {
            controller.step(game, action, time);
        }

        // Assert
        // Verify UP and DOWN actions were handled
        verify(menu).previousEntry();
        verify(menu).nextEntry();

        // Verify SELECT action set the state
        verify(game).setState(any(InfoState.class));
    }
}
