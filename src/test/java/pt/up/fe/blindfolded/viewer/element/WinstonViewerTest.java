package pt.up.fe.blindfolded.viewer.element;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.winston.*;
import pt.up.fe.blindfolded.viewer.*;

import java.io.IOException;

class WinstonViewerTest {

    private SpriteLoader spriteLoaderMock;
    private Sprite spriteMock;
    private WinstonViewer winstonViewer;
    private LanternaGUI guiMock;
    private Winston winstonMock;

    @BeforeEach
    void setUp() throws IOException {
        spriteLoaderMock = mock(SpriteLoader.class);
        guiMock = mock(LanternaGUI.class);
        spriteMock = mock(Sprite.class);

        // Mock the sprite loading
        when(spriteLoaderMock.getSprite(anyString())).thenReturn(spriteMock);

        // Initialize the WinstonViewer
        winstonViewer = new WinstonViewer(spriteLoaderMock);

        // Mock the Winston
        winstonMock = mock(Winston.class);
    }

    @Test
    void testDrawWinstonIdleState() {
        // Arrange: Mock winston state and position for IdleState
        when(winstonMock.getState()).thenReturn(new IdleState(WinstonDirection.LEFT));
        when(winstonMock.getCurrentDirection()).thenReturn(WinstonDirection.LEFT);
        when(winstonMock.getPosition()).thenReturn(new Position(5, 10));

        long frameCount = 0; // Arbitrary frame count (Idle states have a single sprite)

        // Act: Call the draw method
        winstonViewer.draw(winstonMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 5, 10);
    }

    @Test
    void testDrawWinstonWalkingState() {
        // Arrange: Mock winston state and position for WalkingState
        when(winstonMock.getState()).thenReturn(new WalkingState(WinstonDirection.RIGHT));
        when(winstonMock.getCurrentDirection()).thenReturn(WinstonDirection.RIGHT);
        when(winstonMock.getPosition()).thenReturn(new Position(7, 14));

        long frameCount = 1; // Second frame in walking animation (should alternate between 2 sprites)

        // Act: Call the draw method
        winstonViewer.draw(winstonMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 7, 14);
    }

    @Test
    void testWalkingStateSpriteCycling() {
        // Arrange: Mock winston state and position for WalkingState
        when(winstonMock.getState()).thenReturn(new WalkingState(WinstonDirection.UP));
        when(winstonMock.getCurrentDirection()).thenReturn(WinstonDirection.UP);
        when(winstonMock.getPosition()).thenReturn(new Position(10, 20));

        long frameCount = 3; // Cycle through walking sprites

        // Act: Call the draw method
        winstonViewer.draw(winstonMock, guiMock, frameCount);

        // Assert: Verify that sprite.draw() was called with correct position
        verify(spriteMock).draw(guiMock, 10, 20);
    }

    @Test
    void testNoSpriteForInvalidState() {
        // Arrange: Mock winston with an invalid state
        when(winstonMock.getState()).thenReturn(mock(WinstonState.class)); // Invalid state

        long frameCount = 0;

        // Act: Call the draw method
        winstonViewer.draw(winstonMock, guiMock, frameCount);

        // Assert: Verify that no sprite is drawn for invalid state
        verify(spriteMock, never()).draw(any(), anyInt(), anyInt());
    }
}
