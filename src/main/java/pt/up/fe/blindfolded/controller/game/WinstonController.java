package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Lock;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.model.game.room.RoomRender;
import pt.up.fe.blindfolded.states.GamePlayState;

import java.awt.*;
import java.io.IOException;

public class WinstonController extends GameController {
    private final Winston winston;
    private static final int MOVEMENT_SPEED = 1;

    public WinstonController(Room room) {
        super(room);
        this.winston = room.getWinston();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException, FontFormatException {
        System.out.println("Action received: " + action); // Debug print
        if (!hasInfoObject(getModel().getWinston().getPosition())) {
            getModel().getWinston().setNoInformation();
        }
        switch (action) {
            case UP -> {
                moveWinston(WinstonDirection.UP);
                updateWinstonPosition(0, -MOVEMENT_SPEED, action, game);
                winston.setNoInteracted();
            }
            case DOWN -> {
                moveWinston(WinstonDirection.DOWN);
                updateWinstonPosition(0, MOVEMENT_SPEED, action, game);
                winston.setNoInteracted();
            }
            case LEFT -> {
                moveWinston(WinstonDirection.LEFT);
                updateWinstonPosition(-MOVEMENT_SPEED, 0, action, game);
                winston.setNoInteracted();
            }
            case RIGHT -> {
                moveWinston(WinstonDirection.RIGHT);
                updateWinstonPosition(MOVEMENT_SPEED, 0, action, game);
                winston.setNoInteracted();
            }
            case NONE -> {
                if (winston.getState() instanceof WalkingState) {
                    stopWinston();
                }
            }
            case INTERACT -> {
                GameObject interactable = checkObjects(getModel().getWinston().getPosition());
                if (interactable != null){
                    winston.setInteracted(interactable);
                    winston.setInfo(interactable.getInfo());
                    winston.setInfoUnlocked(interactable.getInfoUnlocked());
                    interactable.interact();
                    if (!(interactable instanceof Lock)) {
                        winston.addInventory(interactable);
                    }

                }

            }
        }

        checkObjects(winston.getPosition());
    }

    private void moveWinston(WinstonDirection direction) {
        //moveWinston() is only responsible for updating state and direction, no Position is managed here
        System.out.println("Move command received: " + direction);
        winston.setDirection(direction);
        winston.setState(new WalkingState(direction));
        System.out.println("After move - Direction: " + winston.getCurrentDirection()
                + ", State: " + winston.getState().getClass().getSimpleName());
    }

    private void stopWinston() {
        System.out.println("Stop command received");
        WinstonDirection currentDir = winston.getCurrentDirection();
        winston.setState(new IdleState(currentDir));
        System.out.println("After stop - Direction: " + winston.getCurrentDirection()
                + ", State: " + winston.getState().getClass().getSimpleName());
    }

    private void updateWinstonPosition(int deltaX, int deltaY, GUI.ACTION action, Game game) throws IOException, FontFormatException {
        //First get new position
        Position newPosition = new Position(
                winston.getPosition().getX() + deltaX,
                winston.getPosition().getY() + deltaY
        );
        if (getModel().isDoor(newPosition) != null){
            winston.setPosition(newPosition);
            winston.reversePosition(action, newPosition, getModel().getWidth(), getModel().getHeight());
            game.setState(new GamePlayState(new RoomRender(getModel().isDoor(newPosition).getFileName()).createRoom(),game.getSpriteLoader()));
        }

        //Is winston able to go to that position ? - through isValid Position()
        else if (isValidPosition(newPosition)) {
            winston.setPosition(newPosition);
        }
    }

    private boolean isValidPosition(Position position) {
        // Check room boundaries
        if (position.getX() < 0 || position.getY() < 0) return false;
        if (position.getX() >= getModel().getWidth() ||
                position.getY() >= getModel().getHeight()) return false;

        // Check if position is empty or has interactable object
        return getModel().isEmpty(position);//|| getModel().isObject(position);
    }

    private GameObject checkObjects(Position position) {
        int[][] directions = {

                {-1, -1}, {0, -1}, {1, -1}, // Upper row
                {1, 0},{0, 0}, {-1, 0},  // Sides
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

    private boolean hasInfoObject(Position position) {
        int[][] directions = {

                {-1, -1}, {0, -1}, {1, -1}, // Upper row
                {1, 0}, {0, 0}, {-1, 0},  // Sides
                {1, 1}, {0, 1}, {-1, 1}   // Lower row
        };
        for (int[] direction : directions) {
            Position adjacentPosition = new Position(
                    position.getX() + direction[0],
                    position.getY() + direction[1]
            );

            // Check if there is a Object at the adjacent position
            if (getModel().getInfoObject(adjacentPosition) != null) {
                getModel().getWinston().setInformation(getModel().getInfoObject(adjacentPosition).getInfo());
                return true;

            }
        }
        return false;
    }
}

/*private void updateWinstonState(){
        Position currentPosition = winston.getPosition();
        WinstonDirection direction = winston.getCurrentDirection();

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (action == GUI.ACTION.UP) moveWinstonUp();
        if (action == GUI.ACTION.RIGHT) moveWinstonRight();
        if (action == GUI.ACTION.DOWN) moveWinstonDown();
        if (action == GUI.ACTION.LEFT) moveWinstonLeft();
    }
} */