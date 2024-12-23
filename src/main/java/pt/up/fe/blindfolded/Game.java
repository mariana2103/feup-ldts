package pt.up.fe.blindfolded;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.states.MenuState;
import pt.up.fe.blindfolded.states.State;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;

public class Game {
    private final LanternaGUI gui;
    private State state;
    private final SpriteLoader spriteLoader;

    public Game() throws FontFormatException, IOException, URISyntaxException {
        this.gui = new LanternaGUI(272, 304); //15 10
        this.spriteLoader = new SpriteLoader();
        this.state = new MenuState(new Menu("Menu", Arrays.asList("Start", "Controls","Exit")),spriteLoader);
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    public SpriteLoader getSpriteLoader() {
        return spriteLoader;
    }

    public void setState(State state) {
        this.state = state;
    }

    private void start() throws IOException, FontFormatException {
        int FPS = 10;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            }
            catch (InterruptedException ignored) {
            }
        }
        gui.close();
    }
}