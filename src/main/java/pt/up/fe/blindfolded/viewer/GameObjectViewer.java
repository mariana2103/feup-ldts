package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.GameObject;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

public class GameObjectViewer implements ElementViewer<GameObject>{
    @Override
    public void draw(GameObject model, TerminalScreen screen) {
        screen.setCharacter(model.getX(), model.getY(), TextCharacter.fromCharacter('O')[0]);
    }
}

