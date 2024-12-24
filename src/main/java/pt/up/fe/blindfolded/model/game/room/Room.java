package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.*;
import pt.up.fe.blindfolded.model.game.elements.room.Door;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.util.List;

public class Room {
    //private final Room room;
    private final int width;
    private final int height;

    private List <Dog> dogs;
    private List <Ghost> ghosts;
    private static Winston winston;

    private List<NPC> nPCs;
    private List<Tile> tiles;
    private List<Key> keys;
    private List<Lock> locks;
    private List<InfoObject> infoObjects;
    private List<Wall> walls;
    private List<Door> doors;
    private List<Shovel> shovels;
    private List<Vaccum> vaccums;
    private List<Leash> leashes;


    public Room(int width, int height) {
        //this.room = room;
        this.width = width;
        this.height = height;
        if (winston == null){
            winston = new  Winston(8,14);
        }
    }

    //Checks collisions
    public boolean isEmpty(Position position) {
        // Check walls
        if (walls != null) {
            for (Wall wall : walls) {
                if (wall.getPosition().equals(position)) {
                    return false;
                }
            }
        }

        if (dogs != null) {
            for (Dog doggo : dogs) {
                if (doggo.getPosition().equals(position)) {
                    return false;
                }
            }
        }

        if (ghosts != null) {
            for (Ghost ghost : ghosts) {
                if (ghost.getPosition().equals(position)) {
                    return false;  
                }
            }
        }

        if (winston.getPosition().equals(position)) { //dogs and other npcs cant clash with him
            return false;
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

    public Door isDoor(Position position) {
        for (Door door : doors){
            if (door.getPosition().equals(position)){
                return door;
            }
        }
        return null;
    }

    public Dog isDog(Position position) {
        for (Dog dog : dogs){
            if (dog.getPosition().equals(position)){
                return dog;
            }
        }
        return null;
    }

    public Ghost isGhost(Position position) {
        for (Ghost ghost : ghosts){
            if (ghost.getPosition().equals(position)){
                return ghost;
            }
        }
        return null;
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

    //DOG
    public List<Dog> getDog() {
        return dogs;}

    public void setDog(List<Dog> dog) {
        this.dogs = dog;
    }

    //GHOST
    public List<Ghost> getGhost() {
        return ghosts;}

    public void setGhost(List<Ghost> ghost) {
        this.ghosts = ghost;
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

        this.infoObjects = infoObjects;;
        for (InfoObject infoObject : infoObjects) {
            System.out.println(infoObject); // This assumes InfoObject has a proper toString() method
        }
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

    public List<Door> getDoors() {
        return this.doors;
    }

    public void setDoors(List<Door> doors) {
        this.doors = doors;
    }


    public List<Shovel> getShovels() {
        return this.shovels;
    }

    public void setShovels(List<Shovel> shovels) {
        this.shovels = shovels;
    }


    public List<Vaccum> getVaccums() {
        return this.vaccums;
    }

    public void setVaccums(List<Vaccum> vaccums) {
        this.vaccums = vaccums;
    }

    public void setLeashes(List<Leash> leashes) {
        this.leashes = leashes;
    }


    /*public boolean isNPC(Position position) {
        for (NPC npc : nPCs)
            if (npc.getPosition().equals(position))
                return true;
        return false;
    }
     */


    public Door getDoor(Position position) {
        for (Door door: doors) { // Assuming `elements` is a collection of all elements
            if (door.getPosition().equals(position)) {
                return door; // Return the Door object at the position
            }
        }
        return null; // No Door found at the position
    }

    public GameObject getObject(Position position) {
        for (Lock lock : locks)
            if (lock.getPosition().equals(position))
                return lock;
        for (Key key: keys)
            if (key.getPosition().equals(position))
                return key;
        for (Vaccum vaccum: vaccums)
            if (vaccum.getPosition().equals(position))
                return vaccum;
        for (Shovel shovel: shovels)
            if (shovel.getPosition().equals(position))
                return shovel;
        for (Leash leash: leashes)
            if (leash.getPosition().equals(position))
                return leash;
        return null;

    }
    public InfoObject getInfoObject(Position position) {
        for (InfoObject info : infoObjects)
            if (info.getPosition().equals(position)){
                return info;}
        return null;

    }
    public boolean isObject(Position position) {
        return (getObject(position) != null);
    }

    public boolean isKey(Position position) {
        return (getObject(position) instanceof Key);
    }

    public List<Ghost> getGhosts() {
        return this.ghosts;
    }
    public void setGhosts(List<Ghost> ghosts) {
        this.ghosts = ghosts;
    }
    public List<Dog> getDogs() {
        return this.dogs;
    }
    public void setDogs(List<Dog> dogs) {
        this.dogs = dogs;
    }


}
