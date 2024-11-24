import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class ScreenMaker {
    private static TerminalScreen screen;
    private static ScreenMaker instance;

    private ScreenMaker() throws IOException {
        try {
            TerminalSize terminalSize = new TerminalSize(96, 36);
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                    .setInitialTerminalSize(terminalSize)
                    .setTerminalEmulatorTitle("Blindfolded");
            Terminal terminal = terminalFactory.createTerminal();

            screen = new TerminalScreen(terminal);
            screen.setCursorPosition(null); // we don't need a cursor
            screen.startScreen(); // screens must be started

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ScreenMaker getInstance() throws IOException {
        if (instance == null) {
            instance = new ScreenMaker();
        }
        return instance;
    }

    public TerminalScreen getScreen() {
        return screen;
    }
}

