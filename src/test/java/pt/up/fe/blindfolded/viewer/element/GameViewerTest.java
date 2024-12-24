package pt.up.fe.blindfolded.viewer.element;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.*;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

class GameViewerTest {

    private LanternaGUI lanternaGUIMock;
    private TileViewer tileViewerMock;
    private WallViewer wallViewerMock;
    private WinstonViewer winstonViewerMock;
    private DogViewer dogViewerMock;
    private GhostViewer ghostViewerMock;
    private EntryViewer entryViewerMock;
    private Winston winstonMock;
    private Room roomMock;
    private ViewerManager viewerManagerMock;
    private GameViewer<Room> gameViewer;

    @BeforeEach
    void setUp() throws IOException {
        lanternaGUIMock = mock(LanternaGUI.class);
        tileViewerMock = mock(TileViewer.class);
        wallViewerMock = mock(WallViewer.class);
        winstonViewerMock = mock(WinstonViewer.class);
        dogViewerMock = mock(DogViewer.class);
        ghostViewerMock = mock(GhostViewer.class);
        entryViewerMock = mock(EntryViewer.class);
        winstonMock = mock(Winston.class);
        roomMock = mock(Room.class);
        viewerManagerMock = mock(ViewerManager.class);

        // Mock viewer manager
        when(viewerManagerMock.getTileViewer()).thenReturn(tileViewerMock);
        when(viewerManagerMock.getWallViewer()).thenReturn(wallViewerMock);
        when(viewerManagerMock.getWinstonViewer()).thenReturn(winstonViewerMock);
        when(viewerManagerMock.getDogViewer()).thenReturn(dogViewerMock);
        when(viewerManagerMock.getGhostViewer()).thenReturn(ghostViewerMock);
        when(viewerManagerMock.getEntryViewer()).thenReturn(entryViewerMock);

        // Initialize GameViewer
        gameViewer = new GameViewer<>(roomMock, viewerManagerMock);
    }




    @Test
    void testWinstonInteractionDisplay() throws IOException {
        // Arrange: Mock Winston's interaction status
        when(roomMock.getTiles()).thenReturn(Collections.emptyList());
        when(roomMock.getWalls()).thenReturn(Collections.emptyList());
        when(roomMock.getDogs()).thenReturn(Collections.emptyList());
        when(roomMock.getGhosts()).thenReturn(Collections.emptyList());
        when(roomMock.getWinston()).thenReturn(winstonMock);

        // Winston is interactable
        when(winstonMock.isInteractable()).thenReturn(true);
        when(winstonMock.isInteracted()).thenReturn(null);

        // Act: Call the drawElements method
        gameViewer.drawElements(lanternaGUIMock);

        // Assert: Verify that the interaction prompt is displayed
        verify(entryViewerMock, times(1)).draw(eq(new Position(20, 280)),
                eq("Press 'E' to interact"),
                eq(StateViewer.GAME_TEXT_COLOR),
                eq(lanternaGUIMock),
                eq(1));
    }

    @Test
    void testDrawElementsWithInteractedWinston() throws IOException {
        // Arrange: Mock Winston's information when interacted
        when(roomMock.getTiles()).thenReturn(Collections.emptyList());
        when(roomMock.getWalls()).thenReturn(Collections.emptyList());
        when(roomMock.getDogs()).thenReturn(Collections.emptyList());
        when(roomMock.getGhosts()).thenReturn(Collections.emptyList());
        when(roomMock.getWinston()).thenReturn(winstonMock);

        // Winston is interacted and unlocked
        when(winstonMock.isInteractable()).thenReturn(false);
        when(winstonMock.isInteracted()).thenReturn( mock(GameObject.class));
        when(winstonMock.isInteracted().isUnlocked()).thenReturn(true);
        when(winstonMock.getInfoUnlocked()).thenReturn("Unlocked Info");

        // Act: Call the drawElements method
        gameViewer.drawElements(lanternaGUIMock);

        // Assert: Verify that the unlocked information is displayed
        verify(entryViewerMock, times(1)).draw(eq(new Position(20, 270)),
                eq("Unlocked Info"),
                eq(StateViewer.GAME_TEXT_COLOR),
                eq(lanternaGUIMock),
                eq(1));
    }
}
