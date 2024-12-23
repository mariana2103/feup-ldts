package pt.up.fe.blindfolded.model.game.elements.room;

import pt.up.fe.blindfolded.model.game.elements.Element;

import java.util.Arrays;
import java.util.List;

public class Wall extends Element {
    private final char character;
    public static List<Character> allWallChars = Arrays.asList('Q','R','S','T','U','V','d','X','A','B','C','D','E','F','G','M','a','b','d','e','n','W', 'f', 'g'
    ,'i','j','k','t','w', 'x', 'y', 'z', '1', '2','3','4','8', '9','0', '!', '#','$', '%','(', ')','*','+', ',', '-', '.','<','>','@','~','"','&','/',':', ';',
        '=', '?','N','[');

    public Wall(int x, int y, char character) {
        super(x, y);
        this.character = character;
    }

    public char getCharacter() {
        return character;
    }
}
