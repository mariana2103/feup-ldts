package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.screen.TerminalScreen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class ScreenMakerTest {

    @BeforeEach
    void setUp() throws IOException {
        // Mock the Terminal and TerminalScreen
        Terminal mockTerminal = mock(Terminal.class);
        TerminalScreen mockScreen = mock(TerminalScreen.class);

        // Mock the DefaultTerminalFactory to return the mock Terminal and Screen
        DefaultTerminalFactory mockTerminalFactory = mock(DefaultTerminalFactory.class);
        when(mockTerminalFactory.createTerminal()).thenReturn(mockTerminal);
        when(mockTerminalFactory.createScreen()).thenReturn(mockScreen);

        // Use the mocked factory for the ScreenMaker instance
        // We will use reflection or modify the ScreenMaker code to inject mocks if needed
    }

    @Test
    void testSingletonInstance() throws IOException {
        // Mock the behavior of ScreenMaker
        ScreenMaker instance1 = ScreenMaker.getInstance();
        ScreenMaker instance2 = ScreenMaker.getInstance();

        // Assert that both instances are the same
        assertSame(instance1, instance2, "getInstance() should return the same instance every time");
    }
    @Test
    void testPrivateConstructor() throws IOException {
        // Directly call the getInstance() method to test the behavior of the private constructor
        ScreenMaker screenMaker = ScreenMaker.getInstance();

        // Ensure that the instance is not null
        assertNotNull(screenMaker);

        // Ensure that the screen object was initialized and is not null
        assertNotNull(screenMaker.getScreen());
    }
}
