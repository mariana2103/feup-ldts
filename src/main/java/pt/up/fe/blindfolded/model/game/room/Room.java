package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.model.game.elements.Winston;
import pt.up.fe.blindfolded.model.game.elements.Object;

import java.util.List;

public class Room {
    private final int width;
    private final int height;

    private Winston winston;

    private List<NPC> nPCs;
    private List<Tile> tiles;
    private List<Object> objects;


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

    public void setTiles(List<Tile> tiles) {
        this.tiles= tiles;
    }

    public void setObjects(List<Object> objects) {
        this.objects = objects;
    }
    public List<Object> getObjects() {
        return objects;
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
