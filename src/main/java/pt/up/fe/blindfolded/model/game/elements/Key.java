package pt.up.fe.blindfolded.model.game.elements;

public class Key extends Object {
    private boolean used = false;

    public Key(int x, int y, char type) {
        super(x, y, type);
    }

    public void setUsed() {
        used = true;
    }
}
