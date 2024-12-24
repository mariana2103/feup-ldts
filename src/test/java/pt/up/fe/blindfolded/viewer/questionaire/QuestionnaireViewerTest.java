package pt.up.fe.blindfolded.viewer.questionaire;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.menu.LifeViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.IOException;
import java.util.Arrays;

public class QuestionnaireViewerTest {

    private QuestionnaireViewer<Questionaire> viewer;
    private Questionaire mockQuestionaire;
    private GUI mockGui;
    private ViewerManager mockViewerManager;
    private EntryViewer mockEntryViewer;
    private LifeViewer mockLifeViewer;
    private MockedStatic<Questionaire> mockedStatic;

    @BeforeEach
    public void setUp() throws IOException {
        // Mock static methods of Questionaire
        mockedStatic = mockStatic(Questionaire.class);

        // Mock the static method getCurrentquestion to return a valid question index
        when(Questionaire.getCurrentquestion()).thenReturn(1); // Assume we're testing question 1

        // Mock dependencies
        mockQuestionaire = mock(Questionaire.class);
        mockGui = mock(GUI.class);
        mockViewerManager = mock(ViewerManager.class);
        mockEntryViewer = mock(EntryViewer.class);
        mockLifeViewer = mock(LifeViewer.class);

        // Mock ViewerManager to return mocked viewers
        when(mockViewerManager.getEntryViewer()).thenReturn(mockEntryViewer);
        when(mockViewerManager.getLifeViewer()).thenReturn(mockLifeViewer);

        // Create the QuestionnaireViewer instance
        viewer = new QuestionnaireViewer<>(mockQuestionaire, mockViewerManager);
    }


    @Test
    public void testDrawMethod() throws IOException {
        // Prepare the mock questionaire data
        when(mockQuestionaire.getQuestion()).thenReturn(Arrays.asList(
                "What did the neighbor hear that/made them suspicious of a break-in?"
        ));
        when(mockQuestionaire.getAnswer(0)).thenReturn("Heavy footsteps and a thud");
        when(mockQuestionaire.getAnswer(1)).thenReturn("A car engine revving");
        when(mockQuestionaire.getAnswer(2)).thenReturn("A scream and glass breaking");
        when(mockQuestionaire.getAnswer(3)).thenReturn("Barking from a neighbor’s dog");
        when(mockQuestionaire.getNumberAnswers()).thenReturn(4);
        when(mockQuestionaire.isSelected(0)).thenReturn(false);
        when(mockQuestionaire.isSelected(1)).thenReturn(false);
        when(mockQuestionaire.isSelected(2)).thenReturn(false);
        when(mockQuestionaire.isSelected(3)).thenReturn(false);
        when(Questionaire.getlives()).thenReturn(3);

        // Call the draw method
        viewer.draw(mockGui);

        // Verify that the draw method calls the entryViewer's draw for each answer
        verify(mockEntryViewer).draw(any(), eq("What did the neighbor hear that/made them suspicious of a break-in?"), eq(StateViewer.NOT_SELECTED_COLOR), eq(mockGui), eq(1));
        verify(mockEntryViewer).draw(any(), eq("Heavy footsteps and a thud"), eq(StateViewer.NOT_SELECTED_COLOR), eq(mockGui), eq(1));
        verify(mockEntryViewer).draw(any(), eq("A car engine revving"), eq(StateViewer.NOT_SELECTED_COLOR), eq(mockGui), eq(1));
        verify(mockEntryViewer).draw(any(), eq("A scream and glass breaking"), eq(StateViewer.NOT_SELECTED_COLOR), eq(mockGui), eq(1));
        verify(mockEntryViewer).draw(any(), eq("Barking from a neighbor’s dog"), eq(StateViewer.NOT_SELECTED_COLOR), eq(mockGui), eq(1));
        verify(mockLifeViewer, times(3)).draw(eq(mockGui), anyInt(), eq(2));
        verify(mockGui).refresh();
    }

    @AfterEach
    public void tearDown() {
        // Close the static mock after each test
        if (mockedStatic != null) {
            mockedStatic.close();
        }
    }
}
