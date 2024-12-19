package pt.up.fe.blindfolded.model.game.elements;

public class InfoObject extends Object {

    private boolean readable = false;

    public InfoObject(int x, int y,char type) {
        super(x, y, type);
    }

    public void setReadable() {
        readable = true;

    }
    public void setUnreadable() {
        readable = false;
    }
}
