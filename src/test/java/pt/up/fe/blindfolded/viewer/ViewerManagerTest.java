package pt.up.fe.blindfolded.viewer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

class ViewerManagerTest {

    private SpriteLoader spriteLoaderMock;
    private ViewerManager viewerManager;

    @BeforeEach
    void setUp() throws IOException, FontFormatException {
        // Mock the SpriteLoader, as it is a dependency for many viewers.
        spriteLoaderMock = mock(SpriteLoader.class);

        // Create ViewerManager instance with mocked dependencies
        viewerManager = new ViewerManager(spriteLoaderMock);
    }

    @Test
    void testGetTileViewer() {
        assertNotNull(viewerManager.getTileViewer(), "TileViewer should not be null");
    }

    @Test
    void testGetWallViewer() {
        assertNotNull(viewerManager.getWallViewer(), "WallViewer should not be null");
    }

    @Test
    void testGetWinstonViewer() {
        assertNotNull(viewerManager.getWinstonViewer(), "WinstonViewer should not be null");
    }

    @Test
    void testGetDogViewer() {
        assertNotNull(viewerManager.getDogViewer(), "DogViewer should not be null");
    }

    @Test
    void testGetGhostViewer() {
        assertNotNull(viewerManager.getGhostViewer(), "GhostViewer should not be null");
    }

    @Test
    void testGetEntryViewer() {
        assertNotNull(viewerManager.getEntryViewer(), "EntryViewer should not be null");
    }

    @Test
    void testGetLogoViewer() {
        assertNotNull(viewerManager.getLogoViewer(), "LogoViewer should not be null");
    }

    @Test
    void testGetLifeViewer() {
        assertNotNull(viewerManager.getLifeViewer(), "LifeViewer should not be null");
    }
}
