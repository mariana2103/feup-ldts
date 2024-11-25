package pt.up.fe.blindfolded.model.game.elements;
//Necessary for future visual stuff

public class Tile extends Element {
    private final char character;

    public Tile(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }
    public char getCharacter() {
        return character;
    }
}
