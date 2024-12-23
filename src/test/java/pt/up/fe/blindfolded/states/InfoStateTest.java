package pt.up.fe.blindfolded.states;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.info.InfoController;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.lore.InfoViewer;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class InfoStateTest {

    private InfoState infoState;
    private ViewerManager mockViewerManager;

    @BeforeEach
    public void setUp() throws Exception {
        // Mock dependencies
        Info mockInfo = mock(Info.class);
        SpriteLoader mockSpriteLoader = mock(SpriteLoader.class);
        mockViewerManager = mock(ViewerManager.class);

        // Initialize InfoStateTest object
        infoState = new InfoState(mockInfo, mockSpriteLoader);

    }

    @Test
    public void testCreateStateViewer() {
        // Call createStateViewer method
        StateViewer<Info> stateViewer = infoState.createStateViewer(mockViewerManager);

        // Verify that createStateViewer returns InfoViewer
        assertNotNull(stateViewer, "StateViewer should not be null");
        assertInstanceOf(InfoViewer.class, stateViewer, "StateViewer should be an instance of InfoViewer");
    }

    @Test
    public void testGetController() {
        // Call getController method
        Controller<Info> controller = infoState.getController();

        // Verify that getController returns InfoController
        assertNotNull(controller, "Controller should not be null");
        assertInstanceOf(InfoController.class, controller, "Controller should be an instance of InfoController");
    }
}
