package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.GameObject;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class GameObjectViewerTest {

    private TerminalScreen mockScreen;
    private GameObjectViewer gameObjectViewer;
    private GameObject gameObject;

    @BeforeEach
    void setUp() {
        // Create a mock instance of TerminalScreen
        mockScreen = Mockito.mock(TerminalScreen.class);

        // Initialize GameObjectViewer
        gameObjectViewer = new GameObjectViewer();

        // Create a test GameObject at (5, 10) with a name "TestObject"
        gameObject = new GameObject(5, 10, "TestObject");
    }

    @Test
    void testDraw() {
        // Act: Call the draw method
        gameObjectViewer.draw(gameObject, mockScreen);

        // Assert: Verify that the setCharacter method was called with the correct parameters
        verify(mockScreen).setCharacter(gameObject.getX(), gameObject.getY(), TextCharacter.fromCharacter('O')[0]);
    }

    // Additional tests can be added for different cases, e.g., edge cases, etc.
}
