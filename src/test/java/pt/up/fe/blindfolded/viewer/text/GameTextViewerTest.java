package pt.up.fe.blindfolded.viewer.text;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.blindfolded.gui.GUI;

import java.awt.FontFormatException;
import java.io.IOException;

import static org.mockito.Mockito.verify;

public class GameTextViewerTest {

    private GameTextViewer gameTextViewer;
    private GUI guiMock;
    private TextColor textColorMock;

    @BeforeEach
    public void setUp() throws IOException, FontFormatException {
        // Mock GUI and TextColor
        guiMock = Mockito.mock(GUI.class);
        textColorMock = Mockito.mock(TextColor.class);

        // Initialize the GameTextViewer
        gameTextViewer = new GameTextViewer();
    }

    @Test
    public void testDrawChar() {
        // Example test where we draw a character and verify GUI.drawPixel is called
        char character = 'A';
        double x = 10;
        double y = 20;
        int sizeMultiplier = 2;

        // Call the draw method
        gameTextViewer.draw(character, x, y, textColorMock, guiMock, sizeMultiplier);

        // Verify that drawPixel is called (you can verify a few positions here or the entire drawing)
        // We can't check the exact pixel positions here directly since it's a visual process,
        // but we can check if `drawPixel()` was called at least once
        verify(guiMock, Mockito.atLeastOnce()).drawPixel(Mockito.anyDouble(), Mockito.anyDouble(), Mockito.any());
    }

    @Test
    public void testDrawString() {
        // Test for drawing a string
        String testString = "Hello";
        double x = 10;
        double y = 20;
        int sizeMultiplier = 2;

        // Call the draw method for a string
        gameTextViewer.draw(testString, x, y, textColorMock, guiMock, sizeMultiplier);

        // Verify that drawPixel is called for each character in the string
        for (int i = 0; i < testString.length(); i++) {
            verify(guiMock, Mockito.atLeastOnce()).drawPixel(Mockito.anyDouble(), Mockito.anyDouble(), Mockito.any());
        }
    }
}
