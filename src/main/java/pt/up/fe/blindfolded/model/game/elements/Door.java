package pt.up.fe.blindfolded.model.game.elements;

import java.util.HashMap;
import java.util.Map;

public class Door extends Element {
    private final char character;
    private static final Map<Character, String> characterToFileMap = new HashMap<>();

    static {
        // Define the character-to-file mappings
        characterToFileMap.put('1', "garden");
        characterToFileMap.put('2', "gardenleft");
        characterToFileMap.put('3', "gardenright");
        characterToFileMap.put('4', "hall");
        characterToFileMap.put('5', "kitchen");
        characterToFileMap.put('6', "livingroom");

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
