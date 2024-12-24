package pt.up.fe.blindfolded.model.game.room;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.room.Door;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    private Room room;
    private Winston winston;

    @BeforeEach
    void setUp() {
        room = new Room(10, 10);  // Create a room of size 10x10
        winston = room.getWinston();

        // Setup test data for dogs, ghosts, and walls
        List<Dog> dogs = new ArrayList<>();
        List<Ghost> ghosts = new ArrayList<>();
        List<Tile> tiles = new ArrayList<>();
        List<Wall> walls = new ArrayList<>();

        // Example setup of a dog and ghost
        dogs.add(new Dog(1,1));
        ghosts.add(new Ghost(2,2));
        walls.add(new Wall(0,0,'1'));
        tiles.add(new Tile(3,3,'1'));  // Assuming Tile is walkable

        room.setDog(dogs);
        room.setGhost(ghosts);
        room.setWalls(walls);
        room.setTiles(tiles);
    }

    @Test
    void testIsEmpty_whenPositionIsEmpty_shouldReturnTrue() {
        Position emptyPosition = new Position(3, 3);  // Assuming Tile at (3, 3)
        assertTrue(room.isEmpty(emptyPosition));
    }

    @Test
    void testIsEmpty_whenPositionIsOccupiedByDog_shouldReturnFalse() {
        Position dogPosition = new Position(1, 1);
        assertFalse(room.isEmpty(dogPosition));
    }

    @Test
    void testIsEmpty_whenPositionIsOccupiedByWall_shouldReturnFalse() {
        Position wallPosition = new Position(0, 0);
        assertFalse(room.isEmpty(wallPosition));
    }

    @Test
    void testIsDoor_shouldReturnCorrectDoor() {
        Door door = new Door(5,5,'1');
        room.setDoors(List.of(door));

        assertNotNull(room.isDoor(new Position(5, 5)));
        assertNull(room.isDoor(new Position(1, 1)));
    }

    @Test
    void testGetWinston_shouldReturnCorrectWinston() {
        Winston testWinston = room.getWinston();
        assertNotNull(testWinston);
        assertEquals(winston, testWinston);
    }



    @Test
    void testSetAndGetTiles() {
        Tile tile = new Tile(4,4,'1');
        room.setTiles(List.of(tile));
        assertEquals(tile, room.getTiles().get(0));
    }

    @Test
    void testGetGhosts() {
        assertNotNull(room.getGhost());
        assertEquals(1, room.getGhost().size());
    }
}
