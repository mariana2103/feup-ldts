package pt.up.fe.blindfolded.states;

import org.junit.jupiter.api.BeforeEach;  // JUnit 5 annotation
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;  // JUnit 5 import
import static org.mockito.Mockito.*;
import org.mockito.*;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.IOException;
import java.awt.FontFormatException;

public class StateTest {

    @Mock private Game game;
    @Mock private GUI gui;
    @Mock private Controller<Object> controller;
    @Mock private StateViewer<Object> stateViewer;
    @Mock private SpriteLoader spriteLoader;
    @Mock private ViewerManager viewerManager;

    private State<Object> state;

    // Concrete subclass for testing
    private class TestState extends State<Object> {
        public TestState(Object model, SpriteLoader spriteLoader) throws IOException, FontFormatException {
            super(model, spriteLoader);
        }

        @Override
        protected StateViewer<Object> createStateViewer(ViewerManager viewerManager) {
            return stateViewer;
        }

        @Override
        protected Controller<Object> getController() {
            return controller;
        }
    }

    @BeforeEach  // JUnit 5 annotation to run before each test
    public void setUp() throws IOException, FontFormatException {
        MockitoAnnotations.openMocks(this);
        state = new TestState(new Object(), spriteLoader);
    }

    @Test
    public void testConstructor() throws IOException {
        // Test if the constructor initializes the model, controller, and stateViewer correctly
        assertNotNull(state.getModel(), "Model should be initialized");
        assertNotNull(state.getController(), "Controller should be initialized");
        assertNotNull(state.createStateViewer(viewerManager), "StateViewer should be initialized");
    }

    @Test
    public void testStep() throws IOException, FontFormatException {
        // Given: Mock the GUI to return a specific action
        LanternaGUI.ACTION mockAction = mock(LanternaGUI.ACTION.class);
        when(gui.getNextAction()).thenReturn(mockAction);

        // When: Call the step method
        state.step(game, gui, 1000L);

        // Then: Verify that the controller's step method was called with the correct parameters
        verify(controller).step(game, mockAction, 1000L);

        // Also: Verify that the stateViewer's draw method was called
        verify(stateViewer).draw(gui);
    }

    @Test
    public void testGetModel() {
        // Test if the model returned by getModel is correct
        Object model = state.getModel();
        assertNotNull(model, "Model should not be null");
    }
}


