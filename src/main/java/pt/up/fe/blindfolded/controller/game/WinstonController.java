package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Door;
import pt.up.fe.blindfolded.model.game.elements.InfoObject;
import pt.up.fe.blindfolded.model.game.elements.Key;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.model.game.room.RoomLoader;
import pt.up.fe.blindfolded.states.GamePlayState;

import java.io.IOException;

public class WinstonController extends GameController {
    public WinstonController(Room room) {
        super(room);
    }

    public void moveWinstonLeft(Game game,GUI.ACTION action) throws IOException {
        moveWinston(getModel().getWinston().getPosition().getLeft(),game,action);
    }

    public void moveWinstonRight(Game game,GUI.ACTION action) throws IOException {
        moveWinston(getModel().getWinston().getPosition().getRight(),game, action);
    }

    public void moveWinstonUp(Game game,GUI.ACTION action) throws IOException {
        moveWinston(getModel().getWinston().getPosition().getUp(),game,action);
    }

    public void moveWinstonDown(Game game,GUI.ACTION action) throws IOException {
        moveWinston(getModel().getWinston().getPosition().getDown(),game,action);
    }

    private void moveWinston(Position position,Game game,GUI.ACTION action) throws IOException {
        if (getModel().isEmpty(position)) {
            getModel().getWinston().setPosition(position);
            if (getModel().isNPC(position)) {
                getModel().getWinston().decreasevelocity();
                startVelocityRestoreTimer();
            }
            else if (getModel().getDoor(position) != null) { // Check for a Door
                Door door = getModel().getDoor(position);   // Retrieve the Door object
                // Dynamically load the room based on the Door's associated file
                game.setState(new GamePlayState(new RoomLoader(door.getFileName()).createRoom(),game.getSpriteLoader()));
                getModel().getWinston().reversePosition(action,getModel().getHeight(),getModel().getWidth());
            }
            }
        }




    private Object checkObjects(Position position) {
        boolean interactable = false;
        // Array of relative directions for all 8 surrounding positions
        int[][] directions = {

                {-1, -1}, {0, -1}, {1, -1}, // Upper row
                {1, 0}, {-1, 0},  // Sides
                {1, 1}, {0, 1}, {-1, 1}   // Lower row
        };

        for (int[] direction : directions) {
            Position adjacentPosition = new Position(
                    position.getX() + direction[0],
                    position.getY() + direction[1]
            );

            // Check if there is a Object at the adjacent position
            if (getModel().isObject(adjacentPosition)) {
                getModel().getWinston().setInteractable();
                return getModel().getObject(adjacentPosition);

            }
        }
        getModel().getWinston().setNotInteractable();
        return null;
    }
    private void interactobject(Object object) {
        if (object instanceof Key) {
            getModel().getWinston().addInventory((Key) object);
            ((Key) object).setUsed();
        }
        else if (object instanceof InfoObject) {
            ((InfoObject) object).setReadable();
        }
        }

    private void startVelocityRestoreTimer() {
        new Thread(() -> {
            try {
                Thread.sleep(60000); // Wait for 1 minute (60,000 milliseconds)
                getModel().getWinston().increasevelocity(); // Restore velocity
            } catch (InterruptedException e) {
                e.printStackTrace(); // Handle interrupted exception
            }
        }).start();
    }



    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        Object object = checkObjects(getModel().getWinston().getPosition());
        if (action == GUI.ACTION.UP) moveWinstonUp(game,action);
        if (action == GUI.ACTION.RIGHT) moveWinstonRight(game,action);
        if (action == GUI.ACTION.DOWN) moveWinstonDown(game,action);
        if (action == GUI.ACTION.LEFT) moveWinstonLeft(game,action);
        if (action == GUI.ACTION.INTERACT) interactobject(object);


    }

}