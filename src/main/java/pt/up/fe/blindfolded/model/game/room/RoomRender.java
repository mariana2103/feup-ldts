package pt.up.fe.blindfolded.model.game.room;

import pt.up.fe.blindfolded.controller.game.DogController;
import pt.up.fe.blindfolded.controller.game.WinstonController;
import pt.up.fe.blindfolded.model.game.elements.*;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class RoomRender extends RoomBuilder {
    private final String name;
    private final List<String> lines;
    private int width, height;
    List<Tile> tiles = new ArrayList<>();

    //Regarding the iteration of the lvl's
    //RoomLoader() gets the room txt file to be read
    public RoomRender(String name) throws IOException {
        this.name = name;
        URL resource = RoomRender.class.getResource("/rooms/" + this.name + ".lvl");
        assert resource != null;
        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        lines = readLines(br);
    }

    //readLines() reads all the lines in the level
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
    protected List<Tile> createTiles() {

        // Read file line by line
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char tileChar = line.charAt(x);  // Get the character at position x

                // Check if the character is not a space
                if (tileChar != ' ') {
                    if (Tile.allTileChars.contains(tileChar)){
                        Tile tile = new Tile(x, y, tileChar);
                        tiles.add(tile);
                    };
                }
            }
        }
        return tiles;
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char lineChar = line.charAt(x);  // Get the character at position x

                if (lineChar != ' ') {
                    if (Wall.allWallChars.contains(lineChar)){
                        Wall wall = new Wall(x, y, lineChar);
                        walls.add(wall);
                    }
                }


            }
        }
        return walls;
    }

    @Override
    protected List<Dog> createDog() {
        List<Dog> dogs = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x ++) {
                if (line.charAt(x) == '1') {
                    // Ensure x + 1 is within bounds
                    if (x + 1 < line.length()) {
                        Dog dog = new Dog(x,y);
                        dogs.add(dog);
                        DogController.setupDogPatrol(dog,5,15);
                        //Temporary fix
                        Tile tile = new Tile(x, y, 'I');
                        tiles.add(tile);
                    } else {
                        Dog dog = new Dog(x,y);
                        dogs.add(dog);
                        //Temporary fix
                        Tile tile = new Tile(x, y, 'I');
                        tiles.add(tile);
                    }
                }
            }
        }

        return dogs;
    }

    @Override
    protected List<Ghost> createGhost() {
        List<Ghost> ghosts = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x ++) {
                if (line.charAt(x) == '2') {
                    // Ensure x + 1 is within bounds
                    if (x + 1 < line.length()) {
                        Ghost ghost = new Ghost(x,y);
                        ghosts.add(ghost);
                        //set path here - controller
                        //Temporary fix
                        Tile tile = new Tile(x, y, 'I');
                        tiles.add(tile);
                    } else {
                        Ghost ghost = new Ghost(x,y);
                        ghosts.add(ghost);
                        //Temporary fix
                        Tile tile = new Tile(x, y, 'I');
                        tiles.add(tile);
                    }
                }
            }
        }

        return ghosts;

    }

    protected Winston createWinston() {
        //WORKING - CREATES AN INITIAL WINSTON
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x ++) {//pq dois ?
                if (line.charAt(x) == 'W') {
                    //temporary fix
                    Tile tile = new Tile(x, y, 'I');
                    tiles.add(tile);
                    return new Winston(x , y);
                }
            }
        }
        return null;
    }






    /*@Override
    protected List<InfoObject> createInfoObjects() {
        List<InfoObject> infoObjects = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x += 2) {
                if (line.charAt(x) == 'I') {
                    // Ensure x + 1 is within bounds
                    if (x + 1 < line.length()) {
                        infoObjects.add(new InfoObject(x / 2, y, line.charAt(x + 1)));
                    } else {
                        infoObjects.add(new InfoObject(x / 2, y, ' '));
                    }
                }
            }
        }

        return infoObjects;
    }

     */
    /*
    @Override
    protected List<Lock> createLocks() {
        List<Lock> locks = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x += 2) {
                if (line.charAt(x) == 'L') {
                    // Ensure x + 1 is within bounds
                    if (x + 1 < line.length()) {
                        locks.add(new Lock(x / 2, y, line.charAt(x + 1)));
                    } else {
                        locks.add(new Lock(x / 2, y, ' '));
                    }
                }
            }
        }

        return locks;
    }

     */
    /*
    @Override
    protected List<Key> createKeys() {
        List<Key> keys = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x += 2) {
                if (line.charAt(x) == 'K') {
                    // Ensure x + 1 is within bounds
                    if (x + 1 < line.length()) {
                        keys.add(new Key(x / 2, y, line.charAt(x + 1)));
                    } else {
                        keys.add(new Key(x / 2, y, ' '));
                    }
                }
            }
        }

        return keys;
    }
     */

    /*@Override
    protected List<NPC> createNPCs() {
        List<NPC> npcs = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x += 2) {
                if (line.charAt(x) == 'N') {
                    // Ensure x + 1 is within bounds
                    npcs.add(new NPC(x / 2, y));
                }
            }
        }
        return npcs;
    }

     */


        /*
        List<Wall> walls = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char wallChar = line.charAt(x);  // Get the character at position x

                // Check if the character is not a space
                if (wallChar != ' ') {
                    // Add a new tile for each character that represents a tile
                    walls.add(new Wall(x, y, wallChar));
                }
            }
        }

        return walls;
    }*/
    /*
    protected List<Wall> renderRoom() {
        List<Wall> walls = new ArrayList<>();

        // Read file line by line
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);  // Get each line from the list of lines

            // Loop through each character in the line
            for (int x = 0; x < line.length(); x++) {
                char lineChar = line.charAt(x);  // Get the character at position x

                if (lineChar != ' ') {
                    if (lineChar == 'Q') {
                        Wall wall = new Wall(x, y, lineChar);
                        walls.add(wall);
                    }
                }


            }
        }
        return walls;
    }*/

}