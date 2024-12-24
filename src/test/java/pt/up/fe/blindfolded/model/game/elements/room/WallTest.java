package pt.up.fe.blindfolded.model.game.elements.room;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class WallTest {

    private Wall validWall1;
    private Wall validWall2;
    private Wall invalidWall;

    @BeforeEach
    void setUp() {
        // Initialize valid walls
        validWall1 = new Wall(0, 0, 'Q');
        validWall2 = new Wall(1, 1, 'd');
    }

    @Test
    void testValidWallCreation() {
        // Test valid wall creation
        assertNotNull(validWall1);
        assertNotNull(validWall2);
    }

    @Test
    void testGetCharacterForValidWall() {
        // Test getCharacter method for valid walls
        assertEquals('Q', validWall1.getCharacter());
        assertEquals('d', validWall2.getCharacter());
    }

    @Test
    void testValidCharacterInAllWallChars() {
        // Test that the character is part of the allWallChars list
        assertTrue(Wall.allWallChars.contains(validWall1.getCharacter()));
        assertTrue(Wall.allWallChars.contains(validWall2.getCharacter()));
    }

}
