package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TileTest {

    @Test
    void testConstructorAndGetCharacter() {
        // Arrange
        int x = 3;
        int y = 5;
        char character = 'X';

        // Act
        Tile tile = new Tile(x, y, character);

        // Assert
        assertEquals(x, tile.getX()); // Check x position
        assertEquals(y, tile.getY()); // Check y position
        assertEquals(character, tile.getCharacter()); // Check character
    }
}
