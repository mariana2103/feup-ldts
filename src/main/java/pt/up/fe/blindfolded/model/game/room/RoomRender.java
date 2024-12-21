package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

import java.io.*;
import java.net.URL;
import java.util.*;

public class RoomRender extends RoomBuilder {
    private final List<String> map_lines;
    private final List<String> entities_lines;
    private Winston winston;
    private int width, height;
    List<Tile> tiles = new ArrayList<>();
    /*
    //Regarding the iteration of the lvl's
    //RoomLoader() gets the room txt file to be read
    public RoomRender(String name) throws IOException {
        //MAP
        URL resource = RoomRender.class.getResource("/rooms/" + name + ".lvl");
        assert resource != null;
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        map_lines = readLines(br);
        //LAYER
        resource = RoomRender.class.getResource("/rooms/" + name + "_entities.txt");
        assert resource != null;
        BufferedReader br2 = new BufferedReader(new FileReader(resource.getFile()));
        entities_lines = readLines(br2);
    }

    //readLines() reads all the lines in the file
    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; )
            lines.add(line);
        return lines;
    }*/
    public RoomRender(String name) throws IOException {
        System.out.println("Attempting to load room: " + name);

        // Read map file
        try (InputStream mapStream = RoomRender.class.getResourceAsStream("/rooms/" + name + ".lvl")) {
            if (mapStream == null) {
                System.err.println("ERROR: Map file not found: /rooms/" + name + ".lvl");
                throw new FileNotFoundException("Map file not found: " + name + ".lvl");
            }
            System.out.println("Successfully opened map file: " + name + ".lvl");
            try (BufferedReader br = new BufferedReader(new InputStreamReader(mapStream))) {
                map_lines = readLines(br);
                System.out.println("Successfully read " + map_lines.size() + " lines from map file");
            }
        }

        // Read entities file
        String entitiesPath = "/rooms/" + name + "_entities.txt";
        System.out.println("Attempting to load entities file: " + entitiesPath);
        try (InputStream entityStream = RoomRender.class.getResourceAsStream(entitiesPath)) {
            if (entityStream == null) {
                System.err.println("ERROR: Entities file not found: " + entitiesPath);
                System.err.println("Current class loader: " + RoomRender.class.getClassLoader());
                throw new FileNotFoundException("Entities file not found: " + entitiesPath);
            }
            System.out.println("Successfully opened entities file");
            try (BufferedReader br = new BufferedReader(new InputStreamReader(entityStream))) {
                entities_lines = readLines(br);
                System.out.println("Successfully read " + entities_lines.size() + " lines from entities file");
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

    // Add getter methods to check if files were loaded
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
        String previousLine = null;

        for (String line : entities_lines) {
            // Strip leading/trailing whitespace from the line
            line = line.trim();

            // If the line contains a quoted string (it is the sentence part)
            if (line.startsWith("\"") && line.endsWith("\"")) {
                // Ensure previous line exists and is an info line (e.g., "I 4 8 1")
                if (previousLine != null && previousLine.startsWith("I ")) {
                    String[] parts = previousLine.split(" "); // Split into up to 4 parts
                    if (parts.length == 4) {
                        try {
                            // Parse x and y as integers
                            int x = Integer.parseInt(parts[1]);
                            int y = Integer.parseInt(parts[2]);
                            char objectType = parts[3].charAt(0); // Object type (e.g., '1')

                            // Extract the sentence from the current line (remove quotes)
                            String info = line.substring(1, line.length() - 1); // Remove surrounding quotes

                            // Add to the list
                            infoObjects.add(new InfoObject(x, y, objectType, info));
                        } catch (NumberFormatException e) {
                            System.err.println("Error parsing integers: " + e.getMessage());
                        }
                    }
                }
                // Reset previousLine to null so it waits for the next info line
                previousLine = null;
            } else if (line.startsWith("I ")) {
                // Store the info line for later when a sentence is found
                previousLine = line;
            }
        }

        return infoObjects;
    }


    @Override
    protected List<Lock> createLocks() {
        List<Lock> locks = new ArrayList<>();

        for (String line : entities_lines) {
            if (line.startsWith("L")) {
                String[] parts = line.split(" ", 4); // Split into parts: type, x, y, and character

                if (parts.length >= 3) { // Ensure we have at least type, x, and y
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    char character = parts[3].charAt(0); // Extract the character

                    locks.add(new Lock(x, y, character));
                }
            }
        }

        return locks;
    }


    @Override
    protected List<Key> createKeys() {
        List<Key> keys = new ArrayList<>();

        for (String line : entities_lines) {
            if (line.startsWith("K")) {
                String[] parts = line.split(" ", 4); // Split into parts: type, x, y, and character

                if (parts.length >= 3) { // Ensure we have at least type, x, and y
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    char character = parts[3].charAt(0); // Extract the character

                    keys.add(new Key(x, y, character));
                }
            }
        }

        return keys;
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
    protected Winston createWinston() {
        for (String line : entities_lines) {
            // Check if the line starts with 'D' (Dog) or 'G' (Ghost)
            if (line.startsWith("W")) {
                String[] parts = line.split(" ", 3); // Split into parts: type, x, y

                if (parts.length == 3) { // Ensure we have exactly type, x, and y
                    char type = parts[0].charAt(0); // Extract type
                    try {
                        int x = Integer.parseInt(parts[1]); // Parse x
                        int y = Integer.parseInt(parts[2]); // Parse y

                        // This case shouldn't be reached
                        if (type == 'W') {// Dog NPC
                            winston = new Winston(x, y);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing integers for NPC: " + e.getMessage());
                    }
                }
            }
        }
        if (winston == null) {
            winston = new Winston(5, 5);
        }
        return winston;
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

    /*
    protected List<Wall> renderRoom() {
        List<Wall> walls = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < map_lines.size(); y++) {
            String line = map_lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char wallChar = line.charAt(x);  // Get the character at position x

                // Check if the character is one of the valid wall characters
                if (Wall.allWallChars.contains(wallChar)) {
                    // Add a new wall for each character that represents a wall
                    walls.add(new Wall(x, y, wallChar));
                }
            }
        }

        return walls;
    }

     */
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