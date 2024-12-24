package pt.up.fe.blindfolded.model.game.elements.room;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TileTest {

    private Tile validTile1;
    private Tile validTile2;
    private Tile invalidTile;

    @BeforeEach
    void setUp() {
        // Initialize valid tiles
        validTile1 = new Tile(0, 0, 'q');
        validTile2 = new Tile(1, 1, 'Y');
    }

    @Test
    void testValidTileCreation() {
        // Test valid tile creation
        assertNotNull(validTile1);
        assertNotNull(validTile2);
    }

    @Test
    void testGetCharacterForValidTile() {
        // Test getCharacter method for valid tiles
        assertEquals('q', validTile1.getCharacter());
        assertEquals('Y', validTile2.getCharacter());
    }

    @Test
    void testValidCharacterInAllTileChars() {
        // Test that the character is part of the allTileChars list
        assertTrue(Tile.allTileChars.contains(validTile1.getCharacter()));
        assertTrue(Tile.allTileChars.contains(validTile2.getCharacter()));
    }

    @Test
    void testInvalidTileCharacter() {
        // Test if an invalid character is part of the allTileChars list
        Tile invalidTile = new Tile(2, 2, 'X');
        assertFalse(Tile.allTileChars.contains(invalidTile.getCharacter()));
    }
}
