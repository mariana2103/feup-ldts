package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.game.elements.gameObjects.*;
import pt.up.fe.blindfolded.model.game.elements.room.Door;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;

import java.util.List;

public abstract class RoomBuilder {
    public Room createRoom() {
        Room room = new Room(getWidth(), getHeight());

        room.setTiles(createTiles());
        room.setWalls(createWalls());
        room.setDogs(createDogs());
        room.setGhosts(createGhosts());
        room.setKeys(createKeys());
        room.setLocks(createLocks());
        room.setShovels(createShovels());
        room.setVaccums(createVaccums());
        room.setLeashes(createLeashes());
        room.setInfoObjects(createInfoObjects());
        room.setDoors(createDoors());

        return room;
    }

    protected abstract int getHeight();

    protected abstract int getWidth();

    protected abstract List<Door> createDoors();

    protected abstract List<Tile> createTiles();

    protected abstract List<Wall> createWalls();

    protected abstract List<InfoObject> createInfoObjects();

    protected abstract List<Lock> createLocks();

    protected abstract List<Key> createKeys();

    protected abstract List<Leash> createLeashes();

    protected abstract List<Vaccum> createVaccums();

    protected abstract List<Shovel> createShovels();

    protected abstract List<Dog> createDogs();
    protected abstract List<Ghost> createGhosts();

}
