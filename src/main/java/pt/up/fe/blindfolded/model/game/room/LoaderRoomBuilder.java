package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.model.game.elements.Winston;
import pt.up.fe.blindfolded.model.game.elements.Object;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class LoaderRoomBuilder extends RoomBuilder {
    private final String name;
    private final List<String> lines;

    public LoaderRoomBuilder(String name) throws IOException {
        this.name = name;
        URL resource = LoaderRoomBuilder.class.getResource("/rooms/" + this.name + ".lvl");
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        lines = readLines(br);
    }

    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; )
            lines.add(line);
        return lines;
    }

    @Override
    protected int getWidth() {
        int width = 0;
        for (String line : lines)
            width = Math.max(width, line.length());
        return width;
    }

    @Override
    protected int getHeight() {
        return lines.size();
    }


    @Override
    protected List<Object> createObjects() {
        List<Object> objects = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'O') {

                    objects.add(new Object(x, y));
                }
            }
        }
        return objects;
    }
    @Override
    protected List<NPC> createNPCs() {
        List<NPC> npcs = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'N') {
                    npcs.add(new NPC(x, y)); // Assuming NPC class exists
                }
            }
        }

        return npcs;
    }
    @Override
    protected List<Tile> createTiles() {
        List<Tile> tiles = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'X') {
                    tiles.add(new Tile(x, y,'X')); // Assuming Tile class exists
                }
            }
        }

        return tiles;
    }


    @Override
    protected Winston createWinston() {
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'H') {
                    return new Winston(x, y); // Assuming Winston class exists
                }
            }
        }
        return null;
    }

}