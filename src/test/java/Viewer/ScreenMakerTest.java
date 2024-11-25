import Viewer.ScreenMaker;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

class ScreenMakerTest {

    @BeforeEach
    void setUp() throws IOException {
        // Mock the Terminal and TerminalScreen to isolate the test from real terminal creation
        Terminal mockTerminal = mock(Terminal.class);

        // Mock the TerminalFactory to return the mock Terminal and Screen
        DefaultTerminalFactory terminalFactory = mock(DefaultTerminalFactory.class);
        when(terminalFactory.createTerminal()).thenReturn(mockTerminal);

    }

    @Test
    void testSingletonInstance() throws IOException {
        // Arrange: Get the first instance
        ScreenMaker instance1 = ScreenMaker.getInstance();

        // Get the second instance (should be the same)
        ScreenMaker instance2 = ScreenMaker.getInstance();

        // Assert: Both instances should be the same (Singleton pattern)
        assertSame(instance1, instance2, "getInstance() should return the same instance every time");
    }

}
