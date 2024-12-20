package pt.up.fe.blindfolded.model.game.elements;

import java.util.Arrays;
import java.util.List;

public class Wall extends Element {
    private final char character;
    public static List<Character> allWallChars = Arrays.asList('Q','R','S','T','U','V','d','X','A','B','C','D','E','F','G','M','a','b','e','u', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't');

    public Wall(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }

    public char getCharacter() {
        return character;
    }
}
