package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.util.List;

public class Room {
    //private final Room room;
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
        //this.room = room;
        this.width = width;
        this.height = height;
    }

    /*public getRoom(){
        return room;
    }*/

    public boolean isEmpty(Position position) {
        for (Tile tile : tiles)
            if (tile.getPosition().equals(position))
                return true;
        return false;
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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    //WINSTON
    public Winston getWinston() {return winston;}
    public void setWinston(Winston winston) {
        this.winston = winston;
    }

    //NPCS
    public void setNPCs(List<NPC> nPCs) {
        this.nPCs = nPCs;
    }
    public List<NPC> getNPCs() {
        return nPCs;
    }

    //TILES
    public List<Tile> getTiles() {
        return tiles;
    }
    public void setTiles(List<Tile> tiles) {
        this.tiles= tiles;
    }

    //WALLS
    public List<Wall> getWalls() {
        return walls;
    }
    public void setWalls(List<Wall> walls) {
        this.walls=walls;
    }

    //INFOOBJECTS
    public void setInfoObjects(List<InfoObject> infoObjects) {
        this.infoObjects = infoObjects;
    }
    public List<InfoObject> getInfoObjects() {
        return infoObjects;
    }

    //KEYS
    public List<Key> getKeys() {
        return keys;
    }
    public void setKeys(List<Key> keys) {
        this.keys= keys;
    }

    //LOCKS
    public List<Lock> getLocks() {
        return locks;
    }
    public void setLocks(List<Lock> locks) {
        this.locks= locks;
    }
}
