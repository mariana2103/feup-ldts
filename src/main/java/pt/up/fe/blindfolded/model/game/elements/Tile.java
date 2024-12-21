package pt.up.fe.blindfolded.model.game.elements;

import java.util.Arrays;
import java.util.List;

public class Tile extends Element {
    private final char character;
    public static List<Character> allTileChars = Arrays.asList('q','Y','Z','H','I','J','K','L','O','P','c','@','l','m','n'
    ,'o', 'p','r');

    public Tile(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }
    public char getCharacter() {
        return character;
    }
}
