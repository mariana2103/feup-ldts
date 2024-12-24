package pt.up.fe.blindfolded.viewer.element;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.ghost.*;
import pt.up.fe.blindfolded.viewer.*;
import pt.up.fe.blindfolded.viewer.element.GhostViewer;

import java.io.IOException;

class GhostViewerTest {

    private SpriteLoader spriteLoaderMock;
    private Sprite spriteMock;
    private GhostViewer ghostViewer;
    private LanternaGUI guiMock;
    private Ghost ghostMock;

    @BeforeEach
    void setUp() throws IOException {
        spriteLoaderMock = mock(SpriteLoader.class);
        guiMock = mock(LanternaGUI.class);
        spriteMock = mock(Sprite.class);

        // Mock the sprite loading
        when(spriteLoaderMock.getSprite(anyString())).thenReturn(spriteMock);

        // Initialize the GhostViewer
        ghostViewer = new GhostViewer(spriteLoaderMock);

        // Mock the Ghost
        ghostMock = mock(Ghost.class);
    }

    @Test
    void testDrawGhostAliveState() {
        // Arrange: Mock ghost state and position
        when(ghostMock.getState()).thenReturn(new AliveState(GhostDirection.UP));
        when(ghostMock.getPosition()).thenReturn(new Position(5, 10));

        long frameCount = 3; // Arbitrary frame count

        // Act: Call the draw method
        ghostViewer.draw(ghostMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 5, 10);
    }

    @Test
    void testDrawGhostVanishingState() {
        // Arrange: Mock ghost state and position
        when(ghostMock.getState()).thenReturn(new VanishingState(GhostDirection.UP));
        when(ghostMock.getPosition()).thenReturn(new Position(7, 14));

        long frameCount = 2; // Arbitrary frame count

        // Act: Call the draw method
        ghostViewer.draw(ghostMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 7, 14);
    }

    @Test
    void testVanishingStateFullyVanished() {
        // Arrange: Mock ghost in vanishing state and fully vanished condition
        when(ghostMock.getState()).thenReturn(new VanishingState(GhostDirection.UP));
        when(ghostMock.isFullyVanished()).thenReturn(true); // Ghost is fully vanished
        when(ghostMock.getPosition()).thenReturn(new Position(10, 20));

        long frameCount = 8; // Any frame count, should remain on the last frame of vanishing state

        // Act: Call the draw method
        ghostViewer.draw(ghostMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 10, 20);
    }

    @Test
    void testAliveStateFrameCycling() {
        // Arrange: Mock ghost in alive state and position
        when(ghostMock.getState()).thenReturn(new AliveState(GhostDirection.UP));
        when(ghostMock.getPosition()).thenReturn(new Position(12, 24));

        long frameCount = 10; // Should cycle through alive sprites

        // Act: Call the draw method
        ghostViewer.draw(ghostMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 12, 24);
    }

    @Test
    void testNoSpriteForInvalidState() {
        // Arrange: Mock ghost with an invalid state
        when(ghostMock.getState()).thenReturn(mock(GhostState.class)); // Invalid state

        long frameCount = 3;

        // Act: Call the draw method
        ghostViewer.draw(ghostMock, guiMock, frameCount);

        // Assert: Verify that no sprite is drawn for invalid state
        verify(spriteMock, never()).draw(any(), anyInt(), anyInt());
    }
}
