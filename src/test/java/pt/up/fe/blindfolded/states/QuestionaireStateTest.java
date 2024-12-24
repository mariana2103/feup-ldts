package pt.up.fe.blindfolded.states;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.questionaire.QuestionaireController;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.menu.LifeViewer;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.awt.*;
import java.io.IOException;
import org.junit.jupiter.api.AfterEach;
import org.mockito.MockedStatic;
import pt.up.fe.blindfolded.viewer.questionaire.QuestionnaireViewer;


public class QuestionaireStateTest {

    private QuestionaireState state;
    private ViewerManager viewerManager;

    private MockedStatic<Questionaire> mockedStatic;  // Declare static mock

    @BeforeEach
    public void setUp() throws IOException, FontFormatException {
        // Create the static mock for Questionaire
        mockedStatic = mockStatic(Questionaire.class);

        // Mock the static method getCurrentquestion to return a valid question index
        when(Questionaire.getCurrentquestion()).thenReturn(1); // Assume we're testing question 1

        // Mock dependencies
        Questionaire model = mock(Questionaire.class);
        SpriteLoader spriteLoader = mock(SpriteLoader.class);
        viewerManager = mock(ViewerManager.class);

        // Mock the methods that will be called on ViewerManager
        when(viewerManager.getEntryViewer()).thenReturn(mock(EntryViewer.class));
        when(viewerManager.getLifeViewer()).thenReturn(mock(LifeViewer.class));

        // Create the state to be tested
        state = new QuestionaireState(model, spriteLoader);
    }

    @AfterEach
    public void tearDown() {
        // Close the static mock after each test
        if (mockedStatic != null) {
            mockedStatic.close();
        }

    }

    @Test
    public void testCreateStateViewer() throws IOException {
        // Test if createStateViewer correctly creates a QuestionaireViewer
        StateViewer<Questionaire> stateViewer = state.createStateViewer(viewerManager);

        // Check if the viewer is an instance of QuestionaireViewer
        assertNotNull(stateViewer, "StateViewer should be created");
        assertInstanceOf(QuestionnaireViewer.class, stateViewer, "StateViewer should be an instance of QuestionaireViewer");
    }

    @Test
    public void testGetController() {
        // Test if getController returns the expected controller instance
        Controller<Questionaire> controller = state.getController();

        // Verify the controller is an instance of QuestionaireController
        assertNotNull(controller, "Controller should not be null");
        assertInstanceOf(QuestionaireController.class, controller, "Controller should be an instance of QuestionaireController");
    }

}
