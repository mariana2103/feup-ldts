package pt.up.fe.blindfolded.gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.screen.Screen;
import pt.up.fe.blindfolded.model.Position;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.util.Map;

public class LanternaGUI implements GUI {
    private final Screen screen;
    private final int width;
    private final int height;
    private static AWTTerminalFontConfiguration fontConfig;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
        this.width = 0;
        this.height = 0;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        AWTTerminalFontConfiguration fontConfig = loadFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
        this.width = width;
        this.height = height;
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height + 1);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        return terminalFactory.createTerminal();
    }

    AWTTerminalFontConfiguration loadFont() throws IOException, FontFormatException {
        if (fontConfig == null) {
            InputStream fontStream = getClass().getClassLoader().getResourceAsStream("fonts/font.otf");
            Font font = Font.createFont(Font.TRUETYPE_FONT, fontStream);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(font);

            fontConfig = AWTTerminalFontConfiguration.newInstance(font.deriveFont(Font.PLAIN, 2));
        }
        return fontConfig;
    }

    @Override
    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.Character) {
            Map<Character, ACTION> actionMap = Map.of(
                    'w', ACTION.UP, 'W', ACTION.UP,
                    'd', ACTION.RIGHT, 'D', ACTION.RIGHT,
                    's', ACTION.DOWN, 'S', ACTION.DOWN,
                    'a', ACTION.LEFT, 'A', ACTION.LEFT,
                    'e', ACTION.INTERACT, 'E', ACTION.INTERACT
            );

            return actionMap.getOrDefault(keyStroke.getCharacter(), ACTION.NONE);
        }

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        return ACTION.NONE;
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public void drawPixel(double x, double y, TextColor color) {
        TextGraphics tg = getTextGraphics();
        tg.setBackgroundColor(color);
        tg.setCharacter((int) x, (int) y, ' ');
    }

    private TextGraphics getTextGraphics() {
        return screen.newTextGraphics(); // Reuse the TextGraphics object if needed
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void drawRectangle(double x, double y, int width, int height, TextColor color) {

        TextGraphics tg = getTextGraphics();
        tg.setBackgroundColor(color);
        tg.fillRectangle(new TerminalPosition((int) x, (int) y), new TerminalSize(width, height), ' ');
    }
}
