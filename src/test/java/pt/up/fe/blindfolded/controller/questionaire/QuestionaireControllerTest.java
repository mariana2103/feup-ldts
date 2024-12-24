

package pt.up.fe.blindfolded.controller.questionaire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.states.MenuState;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mockStatic;

public class QuestionaireControllerTest {

    @Mock
    private Game game;

    @Mock
    private Questionaire questionaire;

    @Mock
    private SpriteLoader spriteLoader;  // Mock SpriteLoader

    @InjectMocks
    private QuestionaireController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        // Mock the game to return the spriteLoader
        when(game.getSpriteLoader()).thenReturn(spriteLoader);
    }

    @Test
    public void testStepUpAction() throws IOException, FontFormatException {
        LanternaGUI.ACTION action = LanternaGUI.ACTION.UP;
        long time = 1000L;

        controller.step(game, action, time);

        verify(questionaire).previousAnswer();
    }

    @Test
    public void testStepDownAction() throws IOException, FontFormatException {
        LanternaGUI.ACTION action = LanternaGUI.ACTION.DOWN;
        long time = 1000L;

        controller.step(game, action, time);

        verify(questionaire).nextAnswer();
    }

    @Test
    public void testStepSelectActionCorrect() throws IOException, FontFormatException {
        LanternaGUI.ACTION action = LanternaGUI.ACTION.SELECT;
        long time = 1000L;

        // Mock instance method calls on questionaire
        when(questionaire.isCorrect()).thenReturn(true);

        // Mock static methods with mockStatic (Requires Mockito 3.4.0+)
        try (var mock = mockStatic(Questionaire.class)) {
            mock.when(Questionaire::isfinished).thenReturn(true);

            controller.step(game, action, time);

            verify(game).setState(any(MenuState.class));
        }
    }

    @Test
    public void testStepSelectActionIncorrect() throws IOException, FontFormatException {
        LanternaGUI.ACTION action = LanternaGUI.ACTION.SELECT;
        long time = 1000L;

        // Mock instance method calls on questionaire
        when(questionaire.isCorrect()).thenReturn(false);

        // Mock static methods with mockStatic (Requires Mockito 3.4.0+)
        try (var mock = mockStatic(Questionaire.class)) {
            mock.when(Questionaire::nolives).thenReturn(true);

            controller.step(game, action, time);

            verify(game).setState(any(MenuState.class));
        }
    }
}

