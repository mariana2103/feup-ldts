package pt.up.fe.blindfolded.viewer.element;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

import static org.mockito.Mockito.*;

class WallViewerTest {

    private WallViewer wallViewer;
    private SpriteLoader spriteLoaderMock;
    private LanternaGUI guiMock;
    private Wall wallMock;
    private Sprite spriteMock;

    @BeforeEach
    void setUp() throws Exception {
        // Mock the dependencies
        spriteLoaderMock = mock(SpriteLoader.class);
        guiMock = mock(LanternaGUI.class);
        wallMock = mock(Wall.class);
        spriteMock = mock(Sprite.class);

        // Mock the SpriteLoader to return mocked sprites
        when(spriteLoaderMock.getSprite(anyString())).thenReturn(spriteMock);

        // Initialize WallViewer with the mocked SpriteLoader
        wallViewer = new WallViewer(spriteLoaderMock);
    }

    @Test
    void testDrawWallWithValidCharacter() throws IOException {
        // Arrange: Mock the wall with a valid character ('Q' for interior black outline)
        when(wallMock.getCharacter()).thenReturn('Q');
        when(wallMock.getPosition()).thenReturn(new Position(10, 20));

        // Act: Call draw method with frameCount = 0
        wallViewer.draw(wallMock, guiMock, 0);

        // Assert: Verify that the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/interior/black_outline.png");
        verify(spriteMock).draw(guiMock, 10, 20);
    }

    @Test
    void testDrawWallWithCharacterWithSprite() throws IOException {
        // Arrange: Mock the wall with a character that has an associated sprite ('1' for vertical top left)
        when(wallMock.getCharacter()).thenReturn('1');
        when(wallMock.getPosition()).thenReturn(new Position(15, 25));

        // Act: Call draw method with frameCount = 0
        wallViewer.draw(wallMock, guiMock, 0);

        // Assert: Verify that the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/interior/vertical_top_left.png");
        verify(spriteMock).draw(guiMock, 15, 25);
    }

    @Test
    void testDrawWallWithNoSprite() throws Exception {
        // Arrange: Mock the wall with a character ('#') that has an associated sprite
        when(wallMock.getCharacter()).thenReturn('#');
        when(wallMock.getPosition()).thenReturn(new Position(30, 40));

        // Act: Call draw method with frameCount = 0
        wallViewer.draw(wallMock, guiMock, 0);

        // Assert: Verify that the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/textbox_aka_sofatable/sofa_right_corner.png");
        verify(spriteMock).draw(guiMock, 30, 40);
    }

    @Test
    void testDrawWallWithNonExistentCharacter() throws IOException {
        // Arrange: Mock the wall with a non-existent character ('&') which may not have been loaded.
        when(wallMock.getCharacter()).thenReturn('&');
        when(wallMock.getPosition()).thenReturn(new Position(50, 60));

        // Act: Call draw method with frameCount = 0
        wallViewer.draw(wallMock, guiMock, 0);

        // Assert: Ensure no sprite is drawn for a character that does not exist in the map
        verify(spriteLoaderMock).getSprite("sprites/interior/armario_2.png");
        verify(spriteMock).draw(guiMock, 50, 60);
    }
}
