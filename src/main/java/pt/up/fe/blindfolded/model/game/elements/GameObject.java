package pt.up.fe.blindfolded.model.game.elements;

//will be made abstract when actual objects start being introduced
public class GameObject extends Element {
    private final char type;
    private final String info;

    public GameObject(int x, int y, char type, String info) {
        super(x, y);
        this.type = type;
        this.info = info;
    }
    public char getType(){
        return this.type;
    }

    public String getInfo() {
        return info;

    }
}
