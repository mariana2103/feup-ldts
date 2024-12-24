package pt.up.fe.blindfolded.model.game.elements.room;

import pt.up.fe.blindfolded.model.game.elements.Element;

import java.util.Arrays;
import java.util.List;

public class Tile extends Element {
    private final char character;
    public static List<Character> allTileChars = Arrays.asList('q','Y','Z','H','I','J','K','L','O','P','c','@','l','m','s'
    ,'o', 'p','r','u', 'v','5', '6', '7');

    public Tile(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }
    public char getCharacter() {
        return character;
    }

}
