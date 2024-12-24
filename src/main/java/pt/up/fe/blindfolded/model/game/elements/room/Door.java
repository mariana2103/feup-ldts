package pt.up.fe.blindfolded.model.game.elements.room;

import pt.up.fe.blindfolded.model.game.elements.Element;

import java.util.HashMap;
import java.util.Map;

public class Door extends Element {
    private final char character;
    private static final Map<Character, String> characterToFileMap = new HashMap<>();

    static {
        // Define the character-to-file mappings
        characterToFileMap.put('1', "middle_garden");
        characterToFileMap.put('2', "left_garden");
        characterToFileMap.put('3', "right_garden");
        characterToFileMap.put('4', "hall");
        characterToFileMap.put('5', "kitchen");
        characterToFileMap.put('6', "livingroom");
        characterToFileMap.put('7', "leave");


    }

    public Door(int x, int y, char character) {
        super(x, y);
        this.character = character;

        // Ensure the character is mapped to a file
        if (!characterToFileMap.containsKey(character)) {
            throw new IllegalArgumentException("No file mapped to the character: " + character);
        }
    }

    public String getFileName() {
        return characterToFileMap.get(character);
    }
}
