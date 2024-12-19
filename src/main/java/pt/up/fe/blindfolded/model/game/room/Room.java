package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.Object;

import java.util.List;

public class Room {
    private final int width;
    private final int height;

    private static Winston winston = null;

    private List<NPC> nPCs;
    private List<Tile> tiles;
    private List<Key> keys;
    private List<Lock> locks;
    private List<InfoObject> infoObjects;
    private List<Wall> walls;
    private List<Door> doors;


    public Room(int width, int height) {
        this.width = width;
        this.height = height;
        if (winston == null){
            winston = new  Winston(5,5);
        }

    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Winston getWinston() {
        return winston;
    }
    public void setNPCs(List<NPC> nPCs) {
        this.nPCs = nPCs;
    }

    public List<NPC> getNPCs() {
        return nPCs;
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setTiles(List<Tile> tiles) {
        this.tiles= tiles;
    }

    public void setWalls(List<Wall> walls) {
        this.walls=walls;
    }

    public void setInfoObjects(List<InfoObject> infoObjects) {
        this.infoObjects = infoObjects;
    }

    public List<InfoObject> getInfoObjects() {
        return infoObjects;
    }

    public List<Key> getKeys() {
        return keys;
    }

    public void setKeys(List<Key> keys) {
        this.keys= keys;
    }

    public List<Lock> getLocks() {
        return locks;
    }

    public void setLocks(List<Lock> locks) {
        this.locks= locks;
    }

    public List<Door> getDoors() {
        return this.doors;
    }
    public void setDoors(List<Door> doors) {
        this.doors = doors;
    }


    public boolean isEmpty(Position position) {
        for (Wall wall: walls)
            if (wall.getPosition().equals(position))
                return false;
        return true;
    }

    public boolean isNPC(Position position) {
        for (NPC npc : nPCs)
            if (npc.getPosition().equals(position))
                return true;
        return false;
    }


    public Door getDoor(Position position) {
        for (Door door: doors) { // Assuming `elements` is a collection of all elements
            if (door.getPosition().equals(position)) {
                return door; // Return the Door object at the position
            }
        }
        return null; // No Door found at the position
    }

    public Object getObject(Position position) {
        for (InfoObject infoObject: infoObjects)
            if (infoObject.getPosition().equals(position))
                return infoObject;
        for (Lock lock : locks)
            if (lock.getPosition().equals(position))
                return lock;
        for (Key key: keys)
            if (key.getPosition().equals(position))
                return key;
        return null;

    }
    public boolean isObject(Position position) {
        return (getObject(position) != null);
    }

    public boolean isKey(Position position) {
        return (getObject(position) instanceof Key);
    }
}
