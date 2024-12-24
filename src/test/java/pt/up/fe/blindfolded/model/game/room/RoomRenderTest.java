package pt.up.fe.blindfolded.model.game.room;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.*;
import pt.up.fe.blindfolded.model.game.elements.room.Door;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;

import java.io.*;
import java.util.List;

public class RoomRenderTest {

    private RoomRender roomRender;

    @BeforeEach
    public void setUp() throws IOException {
        // Initialize RoomRender with a test room name
        roomRender = new RoomRender("roomtest");  // Adjust this to match your test files
    }

    @Test
    public void testHasMapData() {
        assertTrue(roomRender.hasMapData(), "Room should contain map data");
    }

    @Test
    public void testHasEntityData() {
        assertTrue(roomRender.hasEntityData(), "Room should contain entity data");
    }

    @Test
    public void testCreateWalls() {
        List<Wall> walls = roomRender.createWalls();
        assertNotNull(walls, "Walls should not be null");
        assertFalse(walls.isEmpty(), "There should be at least one wall");
    }

    @Test
    public void testCreateInfoObjects() {
        List<InfoObject> infoObjects = roomRender.createInfoObjects();
        assertNotNull(infoObjects, "InfoObjects list should not be null");
        assertFalse(infoObjects.isEmpty(), "There should be at least one InfoObject");

        // Optionally, check the contents of the first object
        InfoObject firstObject = infoObjects.get(0);
        assertNotNull(firstObject.getInfo(), "InfoObject should have info set");
    }

    @Test
    public void testCreateDoors() {
        List<Door> doors = roomRender.createDoors();
        assertNotNull(doors, "Doors list should not be null");
        assertFalse(doors.isEmpty(), "There should be at least one door");
    }

    @Test
    public void testCreateLocks() {
        List<Lock> locks = roomRender.createLocks();
        assertNotNull(locks, "Locks list should not be null");
        assertFalse(locks.isEmpty(), "There should be at least one lock");
    }

    @Test
    public void testCreateKeys() {
        List<Key> keys = roomRender.createKeys();
        assertNotNull(keys, "Keys list should not be null");
        assertFalse(keys.isEmpty(), "There should be at least one key");
    }

    @Test
    public void testCreateLeashes() {
        List<Leash> leashes = roomRender.createLeashes();
        assertNotNull(leashes, "Leashes list should not be null");
        assertFalse(leashes.isEmpty(), "There should be at least one leash");
    }

    @Test
    public void testCreateVaccums() {
        List<Vaccum> vaccums = roomRender.createVaccums();
        assertNotNull(vaccums, "Vaccums list should not be null");
        assertFalse(vaccums.isEmpty(), "There should be at least one vaccum");
    }

    @Test
    public void testCreateShovels() {
        List<Shovel> shovels = roomRender.createShovels();
        assertNotNull(shovels, "Shovels list should not be null");
        assertFalse(shovels.isEmpty(), "There should be at least one shovel");
    }

    @Test
    public void testMissingMapFile() {
        assertThrows(FileNotFoundException.class, () -> {
            new RoomRender("nonExistentRoom");
        });
    }

    @Test
    public void testMissingEntitiesFile() {
        assertThrows(FileNotFoundException.class, () -> {
            new RoomRender("roomWithoutEntities");
        });
    }


    @Test
    public void testCreateTiles() {
        List<Tile> tiles = roomRender.createTiles();
        assertNotNull(tiles, "Tiles list should not be null");
        assertFalse(tiles.isEmpty(), "There should be at least one tile");

    }
}
