package pt.up.fe.blindfolded;

import pt.up.fe.blindfolded.controller.KeyHandler;
import pt.up.fe.blindfolded.model.GameObject;
import pt.up.fe.blindfolded.model.Winston;
import pt.up.fe.blindfolded.viewer.GameObjectViewer;
import pt.up.fe.blindfolded.viewer.WinstonViewer;
import pt.up.fe.blindfolded.viewer.ScreenMaker;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class Game {
    private Winston winston;
    private KeyHandler keyHandler;
    private ScreenMaker screen;
    private GameObject randomObject;
    private WinstonViewer winstonViewer;
    private GameObjectViewer gameObjectViewer;

    public Game() throws IOException {
        screen = ScreenMaker.getInstance(); // Singleton access
        winston = Winston.getInstance();
        randomObject = new GameObject(30, 20,"Random Object");

        keyHandler = new KeyHandler(winston);

        winstonViewer = new WinstonViewer();
        gameObjectViewer = new GameObjectViewer();

    }

    public void draw() throws IOException {
        screen.getScreen().clear();

        winstonViewer.draw(winston,screen.getScreen());
        gameObjectViewer.draw(randomObject,screen.getScreen());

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