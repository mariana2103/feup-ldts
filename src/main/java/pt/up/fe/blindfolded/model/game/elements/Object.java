package pt.up.fe.blindfolded.model.game.elements;

//will be made abstract when actual objects start being introduced
public class Object extends Element {
    private final char type;

    public Object(int x, int y, char type) {
        super(x, y);
        this.type = type;
    }
    public char getType(){
        return this.type;
    }

}
