package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.Tile;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;


class TileViewerTest {

    private TerminalScreen mockScreen;
    private TileViewer tileViewer;
    private Tile tile;

    @BeforeEach
    void setUp() {
        // Create a mock instance of TerminalScreen
        mockScreen = Mockito.mock(TerminalScreen.class);

        // Initialize TileViewer
        tileViewer = new TileViewer();

        // Create a test Tile at (5, 10) with a character 'X'
        tile = new Tile(5, 10, 'X');
    }

    @Test
    void testDraw() {
        // Act: Call the draw method
        tileViewer.draw(tile, mockScreen);

        // Assert: Verify that the setCharacter method was called with the correct parameters
        verify(mockScreen).setCharacter(tile.getX(), tile.getY(), TextCharacter.fromCharacter('X')[0]);
    }

    // Additional tests can be added for different cases, e.g., edge cases, etc.
}
