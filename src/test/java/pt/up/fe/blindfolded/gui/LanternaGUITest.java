package pt.up.fe.blindfolded.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LanternaGUITest {

    private LanternaGUI gui;
    private Screen mockScreen;

    @BeforeEach
    void setUp() throws IOException {
        mockScreen = Mockito.mock(Screen.class);
        Terminal mockTerminal = Mockito.mock(Terminal.class);
        gui = new LanternaGUI(mockScreen); // Use constructor with mocked screen
    }

    @Test
    void testGetWidth() {
        LanternaGUI testGui = new LanternaGUI(mockScreen);
        assertEquals(0, testGui.getWidth(), "Width should be 0");
    }

    @Test
    void testGetHeight() {
        LanternaGUI testGui = new LanternaGUI(mockScreen);
        assertEquals(0, testGui.getHeight(), "Height should be 0");
    }

    @Test
    void testGetNextActionWhenKeyIsEOF() throws IOException {
        KeyStroke eofKeyStroke = new KeyStroke(KeyType.EOF);
        when(mockScreen.pollInput()).thenReturn(eofKeyStroke);

        assertEquals(LanternaGUI.ACTION.QUIT, gui.getNextAction(), "EOF should return QUIT");
    }

    @Test
    void testGetNextActionWhenKeyIsQuitCharacter() throws IOException {
        KeyStroke quitKeyStroke = KeyStroke.fromString("q");
        when(mockScreen.pollInput()).thenReturn(quitKeyStroke);

        assertEquals(LanternaGUI.ACTION.QUIT, gui.getNextAction(), "Character 'q' should return QUIT");
    }

    @Test
    void testGetNextActionWhenKeyIsW() throws IOException {
        KeyStroke wKeyStroke = KeyStroke.fromString("w");
        when(mockScreen.pollInput()).thenReturn(wKeyStroke);

        assertEquals(LanternaGUI.ACTION.UP, gui.getNextAction(), "Character 'w' should return UP");
    }

    @Test
    void testClear() throws IOException {
        gui.clear();
        verify(mockScreen).clear(); // Verifies that clear was called on the mock screen
    }

    @Test
    void testRefresh() throws IOException {
        gui.refresh();
        verify(mockScreen).refresh(); // Verifies that refresh was called on the mock screen
    }

    @Test
    void testClose() throws IOException {
        gui.close();
        verify(mockScreen).close(); // Verifies that close was called on the mock screen
    }

    @Test
    void testDrawPixel() throws IOException {
        // Mock TextGraphics
        TextGraphics mockTextGraphics = mock(TextGraphics.class);

        // Set up the mocked screen to return the mocked TextGraphics
        when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics);

        // Call the method under test
        gui.drawPixel(5.0, 5.0, TextColor.ANSI.RED);

        // Verify the interactions with the mock
        verify(mockTextGraphics).setBackgroundColor(TextColor.ANSI.RED);
        verify(mockTextGraphics).setCharacter(5, 5, ' ');
    }


    @Test
    void testDrawRectangle() throws IOException {
        // Create a mock of TextGraphics
        TextGraphics mockTextGraphics = mock(TextGraphics.class);

        // Set up the mock screen to return the mock TextGraphics
        when(mockScreen.newTextGraphics()).thenReturn(mockTextGraphics);

        // Call the method under test
        gui.drawRectangle(2, 3, 4, 5, TextColor.ANSI.BLUE);

        // Verify that the correct methods were called on TextGraphics
        verify(mockTextGraphics).setBackgroundColor(TextColor.ANSI.BLUE);
        verify(mockTextGraphics).fillRectangle(
                eq(new TerminalPosition(2, 3)),
                eq(new TerminalSize(4, 5)),
                eq(' ')
        );
    }
    @Test
    void testLoadFont_WhenFontExists() throws IOException, FontFormatException {
        // Ensure the font file is found
        LanternaGUI gui = new LanternaGUI(mock(Screen.class)); // Assuming Screen is mocked

        // Call the method that loads the font
        AWTTerminalFontConfiguration fontConfig = gui.loadFont();

        // Verify that the font is properly loaded (for example, checking the font configuration)
        assertNotNull(fontConfig, "Font configuration should not be null when font is loaded");
    }



}
