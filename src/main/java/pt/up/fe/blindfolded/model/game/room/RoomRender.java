package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.game.elements.gameObjects.*;
import pt.up.fe.blindfolded.model.game.elements.room.Door;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.room.Wall;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.io.*;
import java.util.*;
import java.util.function.Function;

public class RoomRender extends RoomBuilder {
    private final List<String> map_lines;
    private final List<String> entities_lines;
    private Winston winston;
    private int width, height;

    public RoomRender(String name) throws IOException {
        // Read map file
        try (InputStream mapStream = RoomRender.class.getResourceAsStream("/rooms/" + name + ".lvl")) {
            if (mapStream == null) {
                throw new FileNotFoundException("Map file not found: " + name + ".lvl");
            }
            try (BufferedReader br = new BufferedReader(new InputStreamReader(mapStream))) {
                map_lines = readLines(br);
            }
        }
        // Read entities file
        String entitiesPath = "/rooms/" + name + "_entities.txt";
        try (InputStream entityStream = RoomRender.class.getResourceAsStream(entitiesPath)) {
            if (entityStream == null) {
                throw new FileNotFoundException("Entities file not found: " + entitiesPath);
            }
            try (BufferedReader br = new BufferedReader(new InputStreamReader(entityStream))) {
                entities_lines = readLines(br);
            }
        }
    }

    private List<String> readLines(BufferedReader reader) throws IOException {
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        return lines;
    }

    public boolean hasMapData() {
        return map_lines != null && !map_lines.isEmpty();
    }

    public boolean hasEntityData() {
        return entities_lines != null && !entities_lines.isEmpty();
    }

    @Override
    protected int getWidth() {
        int width = 0;
        for (String line : map_lines)
            width = Math.max(width, line.length());
        return width;
    }

    @Override
    protected int getHeight() {
        return map_lines.size();
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < map_lines.size(); y++) {
            String line = map_lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char lineChar = line.charAt(x);  // Get the character at position x

                if (lineChar != ' ') {
                    if (Wall.allWallChars.contains(lineChar)) {
                        Wall wall = new Wall(x, y, lineChar);
                        walls.add(wall);
                    }
                }
            }
        }
        return walls;
    }

    @Override
    protected List<InfoObject> createInfoObjects() {
        List<InfoObject> infoObjects = new ArrayList<>();
        String currentInfoLine = null;
        StringBuilder currentText = new StringBuilder();

        for (String line : entities_lines) {
            line = line.trim();

            // If we encounter a new info line
            if (line.startsWith("I ")) {
                // Process previous info object if it exists
                if (currentInfoLine != null && currentText.length() > 0) {
                    createAndAddInfoObject(infoObjects, currentInfoLine, currentText.toString());
                }

                // Start a new info object
                currentInfoLine = line;
                currentText.setLength(0); // Clear the StringBuilder
            }
            // If we have a quoted line and we're currently building an info object
            else if (currentInfoLine != null && line.startsWith("\"") && line.endsWith("\"")) {
                // Add space between lines if not the first line
                if (currentText.length() > 0) {
                    currentText.append("\n"); // Use newline instead of space to preserve format
                }
                // Remove quotes and add to text
                currentText.append(line.substring(1, line.length() - 1));
            }
            // Ignore any other lines (like those starting with "D")
        }

        // Process the last info object if there is one
        if (currentInfoLine != null && currentText.length() > 0) {
            createAndAddInfoObject(infoObjects, currentInfoLine, currentText.toString());
        }

        return infoObjects;
    }

    private void createAndAddInfoObject(List<InfoObject> infoObjects, String infoLine, String text) {
        String[] parts = infoLine.split(" ");
        if (parts.length == 4) {
            try {
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                InfoObject object = (InfoObject) ObjectFactory.createObject(parts[0].charAt(0) ,x, y, '0');
                object.setInfo(text);
                infoObjects.add(object);

            } catch (NumberFormatException e) {
                System.err.println("Error parsing integers in line: " + infoLine + "\n" + e.getMessage());
            }
        } else {
            System.err.println("Invalid info line format: " + infoLine);
        }
    }

    private <T extends GameObject> List<T> createObjects(char type, Function<ObjectFactoryParams, T> objectCreator) {
        List<T> objects = new ArrayList<>();

        for (int i = 0; i < entities_lines.size(); i++) {
            String line = entities_lines.get(i).trim();

            if (line.startsWith(String.valueOf(type))) {
                String[] parts = line.split(" ", 4); // Split into parts: type, x, y, and character

                if (parts.length >= 4) { // Ensure we have type, x, y, and character
                    try {
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        char character = parts[3].charAt(0);

                        // Read the next two lines for info and infoUnlocked
                        String info = i + 1 < entities_lines.size() ? entities_lines.get(i + 1).trim() : "";
                        String infoUnlocked = i + 2 < entities_lines.size() ? entities_lines.get(i + 2).trim() : "";

                        // Use the provided objectCreator function to create the object
                        T object = objectCreator.apply(new ObjectFactoryParams(type, x, y, character, info, infoUnlocked));
                        objects.add(object);

                        // Skip the next two lines as they are processed
                        i += 2;
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing integers in line: " + line + "\n" + e.getMessage());
                    } catch (IndexOutOfBoundsException e) {
                        System.err.println("Not enough lines to read info or infoUnlocked for object at: " + line + "\n" + e.getMessage());
                    }
                } else {
                    System.err.println("Invalid line format: " + line);
                }
            }
        }

        return objects;
    }
    @Override
    protected List<Lock> createLocks() {
        return createObjects('L', params -> {
            Lock lock = (Lock) ObjectFactory.createObject(params.type, params.x, params.y, params.link);
            lock.setInfo(params.info);
            lock.setInfoUnlocked(params.infoUnlocked);
            return lock;
        });
    }
    @Override
    protected List<Key> createKeys() {
        return createObjects('K', params -> {
            Key key = (Key) ObjectFactory.createObject(params.type, params.x, params.y, params.link);
            key.setInfo(params.info);
            key.setInfoUnlocked(params.infoUnlocked);
            return key;
        });
    }

    @Override
    protected List<Leash> createLeashes() {
        return createObjects('F', params -> { //F for feeling like a freak on a leash with this project
            Leash leash = (Leash) ObjectFactory.createObject(params.type, params.x, params.y, params.link);
            leash.setInfo(params.info);
            leash.setInfoUnlocked(params.infoUnlocked);
            return leash;
        });
    }

    @Override
    protected List<Vaccum> createVaccums() {
        return createObjects('V', params -> {
            Vaccum vaccum = (Vaccum) ObjectFactory.createObject(params.type, params.x, params.y, params.link);
            vaccum.setInfo(params.info);
            vaccum.setInfoUnlocked(params.infoUnlocked);
            return vaccum;
        });
    }
    @Override
    protected List<Shovel> createShovels() {
        return createObjects('S', params -> {
            Shovel shovel = (Shovel) ObjectFactory.createObject(params.type, params.x, params.y, params.link);
            shovel.setInfo(params.info);
            shovel.setInfoUnlocked(params.infoUnlocked);
            return shovel;
        });
    }


    @Override
    protected List<Dog> createDogs() {
        List<Dog> dogs = new ArrayList<>();

        for (String line : entities_lines) {
            // Check if the line starts with 'D' (Dog) or 'G' (Ghost)
            if (line.startsWith("C")) {
                String[] parts = line.split(" ", 3); // Split into parts: type, x, y

                if (parts.length == 3) { // Ensure we have exactly type, x, and y
                    char type = parts[0].charAt(0); // Extract type
                    try {
                        int x = Integer.parseInt(parts[1]); // Parse x
                        int y = Integer.parseInt(parts[2]); // Parse y

                        // This case shouldn't be reached
                        if (type == 'C') {// Dog NPC
                            Dog doggo = new Dog(x, y);
                            doggo.setPatrolBounds(7,9); //dog guarding the door
                            dogs.add(doggo);

                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing integers for NPC: " + e.getMessage());
                    }
                }
            }
        }
        return dogs;
    }

    @Override
    protected List<Ghost> createGhosts() {
        List<Ghost> ghosts = new ArrayList<>();

        for (String line : entities_lines) {
            // Check if the line starts with 'D' (Dog) or 'G' (Ghost)
            if (line.startsWith("G")) {
                String[] parts = line.split(" ", 3); // Split into parts: type, x, y

                if (parts.length == 3) { // Ensure we have exactly type, x, and y
                    char type = parts[0].charAt(0); // Extract type
                    try {
                        int x = Integer.parseInt(parts[1]); // Parse x
                        int y = Integer.parseInt(parts[2]); // Parse y

                        // This case shouldn't be reached
                        if (type == 'G') {// Ghost NPC
                            Ghost ghostie = new Ghost(x, y);
                            ghostie.setPathBounds(6,10,8,12);
                            ghosts.add(ghostie);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing integers for NPC: " + e.getMessage());
                    }
                }
            }
        }
        return ghosts;
    }

    @Override
    protected List<Tile> createTiles() {
        List<Tile> tiles = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < map_lines.size(); y++) {
            String line = map_lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char tileChar = line.charAt(x);  // Get the character at position x

                // Check if the character is one of the valid tile characters
                if (Tile.allTileChars.contains(tileChar)) {
                    // Add a new tile for each character that represents a tile
                    tiles.add(new Tile(x, y, tileChar));
                }
            }
        }

        return tiles;
    }

    @Override
    protected List<Door> createDoors() {
        List<Door> doors = new ArrayList<>();

        for (String line : entities_lines) {
            // Check if the line starts with 'D'
            if (line.startsWith("D")) {
                String[] parts = line.split(" "); // Split into parts by space

                if (parts.length == 4) {
                    try {
                        int x = Integer.parseInt(parts[1]); // Parse x coordinate
                        int y = Integer.parseInt(parts[2]); // Parse y coordinate
                        char type = parts[3].charAt(0);    // Parse type as a single character

                        // Add the new door to the list
                        doors.add(new Door(x, y, type));
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid number format in line: " + line);
                    } catch (IndexOutOfBoundsException e) {
                        System.err.println("Invalid type format in line: " + line);
                    }
                } else {
                    System.err.println("Invalid format for line: " + line);
                }
            }
        }

        return doors;
    }

}