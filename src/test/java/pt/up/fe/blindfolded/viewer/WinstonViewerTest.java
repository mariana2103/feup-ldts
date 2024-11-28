package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.Winston;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class WinstonViewerTest {

    private TerminalScreen mockScreen;
    private WinstonViewer winstonViewer;
    private Winston winston;

    @BeforeEach
    void setUp() {
        // Reset the Winston singleton instance to ensure test isolation
        winston = new Winston(10, 10);

        // Create a mock instance of TerminalScreen
        mockScreen = Mockito.mock(TerminalScreen.class);

        // Initialize WinstonViewer
        winstonViewer = new WinstonViewer();
    }

    @Test
    void testDraw() {
        // Act: Call the draw method with the mock screen and Winston instance
        winstonViewer.draw(winston, mockScreen);

        // Assert: Verify that the setCharacter method was called with the correct parameters
        verify(mockScreen).setCharacter(winston.getX(), winston.getY(), TextCharacter.fromCharacter('X')[0]);
    }

    // Additional tests can be added for other cases, e.g., testing different Winston positions.
}
