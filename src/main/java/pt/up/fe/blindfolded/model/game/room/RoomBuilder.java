package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.game.elements.Winston;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.model.game.elements.Object;

import java.util.List;

public abstract class RoomBuilder {
    public Room createRoom() {
        Room room = new Room(getWidth(), getHeight());

        room.setWinston(createWinston());
        room.setNPCs(createNPCs());
        room.setTiles(createTiles());

        return room;
    }

    protected abstract int getHeight();

    protected abstract int getWidth();

    protected abstract Winston createWinston();

    protected abstract List<Tile> createTiles();

    protected abstract List<NPC> createNPCs();

    protected abstract List<Object> createObjects();
}
