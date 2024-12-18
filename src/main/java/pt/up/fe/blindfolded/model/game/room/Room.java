package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.util.List;

public class Room {
    private final int width;
    private final int height;

    private Winston winston;

    private List<NPC> nPCs;
    private List<Tile> tiles;
    private List<Key> keys;
    private List<Lock> locks;
    private List<InfoObject> infoObjects;
    private List<Wall> walls;


    public Room(int width, int height) {
        this.width = width;
        this.height = height;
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

    public void setWinston(Winston winston) {
        this.winston = winston;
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


    public boolean isEmpty(Position position) {
        for (Tile tile : tiles)
            if (tile.getPosition().equals(position))
                return false;
        return true;
    }
    public boolean isObject(Position position) {
        for (Tile tile : tiles)
            if (tile.getPosition().equals(position))
                return false;
        return true;
    }

    public boolean isNPC(Position position) {
        for (NPC npc : nPCs)
            if (npc.getPosition().equals(position))
                return true;
        return false;
    }

}
