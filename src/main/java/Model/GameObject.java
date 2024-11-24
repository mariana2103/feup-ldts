package Model;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;

public class GameObject {
    protected Position position;
    protected String name;

    public GameObject(int x, int y) {
        position = new Position(x, y);
        name = name;
    }

    public Position getPosition() {
        return position;
    }
    public String getName() {
        return name;
    }

    public void interact() {} //different types of interaction for different types of objects

    public void draw(TerminalScreen screen) throws IOException {
        screen.setCharacter(position.getX(), position.getY(), TextCharacter.fromCharacter('O')[0]);
    }
}
