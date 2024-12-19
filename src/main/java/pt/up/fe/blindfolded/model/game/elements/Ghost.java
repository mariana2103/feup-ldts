package pt.up.fe.blindfolded.model.game.elements;

public class Ghost extends NPC {
    private final char character;

    public Ghost(int x, int y, char character) {
        super(x, y);
        this.character = character;
}
public char getCharacter() {
    return character;
}

}

