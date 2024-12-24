package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class TileViewerTest {

    private TileViewer tileViewer;
    private SpriteLoader spriteLoaderMock;
    private LanternaGUI guiMock;
    private Tile tileMock;
    private Sprite spriteMock;

    @BeforeEach
    void setUp() throws Exception {
        // Mock the dependencies
        spriteLoaderMock = mock(SpriteLoader.class);
        guiMock = mock(LanternaGUI.class);
        tileMock = mock(Tile.class);
        spriteMock = mock(Sprite.class);

        // Mock the SpriteLoader to return mocked sprites
        when(spriteLoaderMock.getSprite(anyString())).thenReturn(spriteMock);

        // Initialize TileViewer with the mocked SpriteLoader
        tileViewer = new TileViewer(spriteLoaderMock);
    }

    @Test
    void testDrawTileWithValidCharacter() throws IOException {
        // Arrange: Mock the tile with a valid character ('q' for black outline)
        when(tileMock.getCharacter()).thenReturn('q');
        when(tileMock.getPosition()).thenReturn(new Position(10, 20));

        // Act: Call draw method with frameCount = 0
        tileViewer.draw(tileMock, guiMock, 0);

        // Assert: Verify that the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/interior/black_outline.png");
        verify(spriteMock).draw(guiMock, 10, 20);
    }




    @Test
    void testDrawTileWithCharacterWithSprite() throws IOException {
        // Arrange: Mock the tile with a valid character ('Y' for ground1)
        when(tileMock.getCharacter()).thenReturn('Y');
        when(tileMock.getPosition()).thenReturn(new Position(15, 25));

        // Act: Call draw method with frameCount = 0
        tileViewer.draw(tileMock, guiMock, 0);

        // Assert: Verify that the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/interior/ground1.png");
        verify(spriteMock).draw(guiMock, 15, 25);
    }


    @Test
    void testDrawTileWithGardenSprite() throws IOException {
        // Arrange: Mock the tile with a character ('H' for garden ground base)
        when(tileMock.getCharacter()).thenReturn('H');
        when(tileMock.getPosition()).thenReturn(new Position(50, 60));

        // Act: Call draw method with frameCount = 0
        tileViewer.draw(tileMock, guiMock, 0);

        // Assert: Verify that the correct garden sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/garden/garden_ground_base.png");
        verify(spriteMock).draw(guiMock, 50, 60);
    }
}
