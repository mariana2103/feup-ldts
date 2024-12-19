package pt.up.fe.blindfolded.model.game.elements;

public class InfoObject extends Object {

    private final String info;
    private boolean readable = false;

    public InfoObject(int x, int y, char type, String info) {
        super(x, y, type);
        this.info = info;
    }

    public void setReadable() {
        readable = true;

    }
    public void setUnreadable() {
        readable = false;
    }

    public String getInfo() {
        return info;
    }
}
