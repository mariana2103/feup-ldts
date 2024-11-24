import Controller.KeyHandler;
import Model.Winston;
import Viewer.PlayerViewer;
import Viewer.ScreenMaker;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Game {
    private Winston winston;
    private KeyHandler keyHandler;
    private ScreenMaker screen;

    public Game() throws IOException {
        screen = ScreenMaker.getInstance(); // Singleton access
        winston = new Winston(10,10); //mudar
        keyHandler = new KeyHandler(winston);
    }

    public void draw() throws IOException {
        screen.getScreen().clear();
        PlayerViewer playerViewer = new PlayerViewer();
        playerViewer.draw(winston,screen.getScreen());
        screen.getScreen().refresh();
    }

    public boolean run() throws IOException {
        KeyStroke key = screen.getScreen().readInput();

        if (key.getKeyType() == KeyType.Escape){
            screen.getScreen().stopScreen(true);
            return false;
        }

        keyHandler.processKey(key);
        draw();
        return true;
    }
}