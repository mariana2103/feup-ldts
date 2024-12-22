package pt.up.fe.blindfolded.model.game.elements;

public class Key extends GameObject {
    private boolean used = false;

    public Key(int x, int y, char type) {
        super(x, y, type, "You just found a key");
    }

    public void setUsed() {
        used = true;
    }
}
