package Model;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;

public abstract class GameObject extends Element  {
    String name;

    public GameObject(int x, int y) {
        super(x,y);
        name = name;
    }

    public String getName() {
        return name;
    }

    public void interact() {} //different types of interaction for different types of objects

    @Override
    public void draw(GameObject model, TerminalScreen screen) throws IOException {
        screen.setCharacter(model.getPosition().getX(), model.getPosition().getY(), TextCharacter.fromCharacter('O')[0]);
    }
}
