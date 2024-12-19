package pt.up.fe.blindfolded.model.game.elements;


public class Dog extends NPC {
    private final char character;

    public Dog(int x, int y, char character) {
        super(x, y);
        this.character = character;
}
public char getCharacter() {
    return character;
}

}

