package pt.up.fe.blindfolded;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.states.MenuState;
import pt.up.fe.blindfolded.states.State;
import pt.up.fe.blindfolded.model.menu.Menu;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;

public class Game {
    private final LanternaGUI gui;
    private State state;

    public Game() throws FontFormatException, IOException, URISyntaxException {
        this.gui = new LanternaGUI(15, 10);
        this.state = new MenuState(new Menu("Menu", Arrays.asList("Start", "Exit")));
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    public void setState(State state) {
        this.state = state;
    }

    private void start() throws IOException {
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