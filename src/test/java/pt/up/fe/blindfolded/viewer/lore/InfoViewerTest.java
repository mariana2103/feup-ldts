package pt.up.fe.blindfolded.viewer.lore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import static org.mockito.Mockito.*;

class InfoViewerTest {

    private InfoViewer<Info> infoViewer;
    private EntryViewer entryViewerMock;
    private GUI guiMock;
    private ViewerManager viewerManagerMock;
    private Info infoMock;

    @BeforeEach
    void setUp() {
        // Mock dependencies
        infoMock = mock(Info.class);
        entryViewerMock = mock(EntryViewer.class);
        guiMock = mock(GUI.class);
        viewerManagerMock = mock(ViewerManager.class);

        when(viewerManagerMock.getEntryViewer()).thenReturn(entryViewerMock);

        // Create InfoViewer instance
        infoViewer = new InfoViewer<>(infoMock, viewerManagerMock);
    }



    @Test
    void testDraw() throws IOException {
        // Set up mock lore
        String loreText = "This is the first line.\nThis is the second line.";
        when(infoMock.getLore()).thenReturn(loreText);

        // Call the draw method
        infoViewer.draw(guiMock);

        // Verify that EntryViewer's draw method is called for each line
        String[] lines = loreText.split("\n");
        for (int i = 0; i < lines.length; i++) {
            verify(entryViewerMock).draw(
                    new Position(10, 10 + (i * 15)),
                    lines[i],
                    StateViewer.NOT_SELECTED_COLOR,
                    guiMock,
                    1
            );
        }
    }

}
