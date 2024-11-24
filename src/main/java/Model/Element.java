package Model;

import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;

public abstract class Element {
    protected Position position;

    public Element(int x, int y) { this.position = new Position(x, y);}

    public Position getPosition() {return this.position;}
    // Getter for position

    public int getX() {return this.position.getX();}
    public int getY() {return this.position.getY();}

    public void setX(int x) {this.position.setX(x);}
    public void setY(int y) {this.position.setY(y);}

    //Element viewer related
    public abstract void draw(GameObject model, TerminalScreen screen) throws IOException;
}