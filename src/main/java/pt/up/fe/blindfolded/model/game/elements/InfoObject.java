package pt.up.fe.blindfolded.model.game.elements;

public class InfoObject extends GameObject {

    private boolean readable = false;

    public InfoObject(int x, int y, char type, String info) {
        super(x, y, type,info);
    }

    public void setReadable() {
        readable = true;

    }
    public void setUnreadable() {
        readable = false;
    }

}
