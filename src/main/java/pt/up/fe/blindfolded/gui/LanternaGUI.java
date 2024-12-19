package pt.up.fe.blindfolded.gui;

import pt.up.fe.blindfolded.model.Position;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import pt.up.fe.blindfolded.model.game.elements.InfoObject;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.Tile;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;

public class LanternaGUI implements GUI {
    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        AWTTerminalFontConfiguration fontConfig = loadSquareFont(); // manter ?
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);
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

    private AWTTerminalFontConfiguration loadSquareFont() throws IOException, FontFormatException {
        InputStream fontStream = getClass().getClassLoader().getResourceAsStream("fonts/font.otf");
        if (fontStream == null) {
            throw new FileNotFoundException("Font file 'fonts/cutefont.ttf' not found!");
        }

        Font font = Font.createFont(Font.TRUETYPE_FONT, fontStream);
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 2);
        return AWTTerminalFontConfiguration.newInstance(loadedFont);
    }


    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.Character) {
            switch (keyStroke.getCharacter()) {
                case 'w':
                    return ACTION.UP;
                case 'd':
                    return ACTION.RIGHT;
                case 's':
                    return ACTION.DOWN;
                case 'a':
                    return ACTION.LEFT;
                case 'e':
                    return ACTION.INTERACT;
                case 'W':
                    return ACTION.UP;
                case 'D':
                    return ACTION.RIGHT;
                case 'S':
                    return ACTION.DOWN;
                case 'A':
                    return ACTION.LEFT;
                case 'E':
                    return ACTION.INTERACT;
            }
        }

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        return ACTION.NONE;
    }

    @Override
    public void drawWinston(Position position) {
        drawCharacter(position.getX(), position.getY(), 'H', "#FFD700", "#eef5ed");
    }

    public void drawInfoObject(Position position) {
        drawCharacter(position.getX(), position.getY(), 'I', "#CC0000", "#eef5ed");
    }

    public void drawNPC(Position position) {
        drawCharacter(position.getX(), position.getY(), 'N', "#FFFFFF", "#eef5ed");
    }

    public void drawTile(Position position) {
        drawCharacter(position.getX(), position.getY(), 'X', "#9dbf9d", "#eef5ed");
    }

    public void drawKey(Position position) {
        drawCharacter(position.getX(), position.getY(), 'K', "#9dbf9d", "#eef5ed");
    }

    public void drawLock(Position position) {
        drawCharacter(position.getX(), position.getY(), 'L', "#9dbf9d", "#eef5ed");
    }

    private void drawCharacter(int x, int y, char c, String color, String backgroundColor) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));  // Set the text color
        tg.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));  // Set the background color

        // Draw the character at the specified position
        tg.putString(x, y, "" + c);  // Place the character at the position
    }

    public void paintBackground(String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(TextColor.Factory.fromString(color));

        // Get the terminal size (width and height)
        int width = screen.getTerminalSize().getColumns();
        int height = screen.getTerminalSize().getRows();

        // Fill the screen with the background color
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tg.putString(x, y, " ");  // Draw a space character to apply the background
            }
        }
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
        TextGraphics tg = screen.newTextGraphics();
        tg.setBackgroundColor(color);
        tg.setCharacter((int) x, (int) y, ' ');
    }

    @Override
    public void drawText(Position position, String text, String color, String backgroundColor) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));  // Set the text (foreground) color
        tg.setBackgroundColor(TextColor.Factory.fromString(backgroundColor));  // Set the background color

        // Put the text at the specified position
        tg.putString(position.getX(), position.getY(), text);
    }
}


