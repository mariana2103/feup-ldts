package pt.up.fe.blindfolded.model.game.elements;

public class Wall extends Element {
    private final char character;

    public Wall(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }

    public char getCharacter() {
        return character;
    }
}
