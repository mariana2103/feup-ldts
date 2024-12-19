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
    public Tile getTileAt(Position position) {
        // Iterate through all tiles to find the one at the given position
        for (Tile tile : tiles) { // Assuming `tiles` is a List<Tile>
            if (tile.getPosition().equals(position)) {
                return tile;
            }
        }
        // If no tile is found at the given position, return null
        return null;
    }
    /*
    public boolean isEmpty(Position position) {
        //isEmpty manages collisions in a way, since it determines what elements winston can step on
        for (Tile tile : tiles){
            if (tile.getPosition().equals(position)){
                return true;}
        }
        for (Wall wall : walls){
            if (wall.getPosition().equals(position)){
                return false;
            }
        }
        return false;
    }*/

    public boolean isEmpty(Position position) {
        // Check walls
        if (walls != null) {
            for (Wall wall : walls) {
                if (wall.getPosition().equals(position)) {
                    return false;
                }
            }
        }

        // Check NPCs
        if (nPCs != null) {
            for (NPC npc : nPCs) {
                if (npc.getPosition().equals(position)) {
                    return false;
                }
            }
        }

        // Check locks
        if (locks != null) {
            for (Lock lock : locks) {
                if (lock.getPosition().equals(position)) {
                    return false;
                }
            }
        }

        // A position is empty if it has a tile (walkable) and no other objects
        if (tiles != null) {
            for (Tile tile : tiles) {
                if (tile.getPosition().equals(position)) {
                    return true;  // Changed from false to true since tiles are walkable
                }
            }
        }

        return false;  // If no tile exists at this position, it's not walkable
    }

    /*
    public boolean isObject(Position position) {
        for (Tile tile : tiles){
            if (tile.getPosition().equals(position)){
                return false;
            }
        }
        return true;
    }
    */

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
