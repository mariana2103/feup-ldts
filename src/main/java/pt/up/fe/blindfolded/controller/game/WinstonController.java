package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;

public class WinstonController extends GameController {
    private final Winston winston;
    private static final int MOVEMENT_SPEED = 1;
    //Movement speed determines how far winston moves per step

    public WinstonController(Room room) {
        super(room);
        this.winston = room.getWinston();
    }

    //Regarding State and direction
    private void moveWinston(WinstonDirection direction) {
        winston.setDirection(direction);
        winston.setState(new WalkingState(direction));
    }

    public void stopWinston(WinstonDirection direction) {
        winston.setState(new IdleState(direction));
    }

    private void updateWinstonPosition(int deltaX, int deltaY) {
        Winston winston = getModel().getWinston();
        int newX = winston.getPosition().getX() + deltaX;
        int newY = winston.getPosition().getY() + deltaY;
        winston.setPosition(new Position(newX, newY));
    }

    private void moveWinstonUp() {
        updateWinstonPosition(0, -MOVEMENT_SPEED);
    }

    private void moveWinstonDown() {
        updateWinstonPosition(0, MOVEMENT_SPEED);
    }

    private void moveWinstonLeft() {
        updateWinstonPosition(-MOVEMENT_SPEED, 0);
    }

    private void moveWinstonRight() {
        updateWinstonPosition(MOVEMENT_SPEED, 0);
    }
    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP -> moveWinstonUp();
            case DOWN -> moveWinstonDown();
            case LEFT -> moveWinstonLeft();
            case RIGHT -> moveWinstonRight();
            default -> {} 
        }
    }

    private int checkObjects(Position position) {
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

            // Check if the adjacent position is empty
            if (getModel().isEmpty(adjacentPosition)) {
                getModel().getWinston().setPosition(adjacentPosition);
            }


            // Check if there is a Object at the adjacent position
            if (getModel().isObject(adjacentPosition)) {
                getModel().getWinston().setPosition(adjacentPosition);
                getModel().getWinston().setInteractable();
            }
        }
        return 0;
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

}

/*private void updateWinstonState(){
        Position currentPosition = winston.getPosition();
        WinstonDirection direction = winston.getCurrentDirection();

        Position newPosition = switch (direction) {
            case UP -> new Position(currentPosition.getX(), currentPosition.getY() - MOVEMENT_SPEED);
            case DOWN -> new Position(currentPosition.getX(), currentPosition.getY() + MOVEMENT_SPEED);
            case LEFT -> new Position(currentPosition.getX() - MOVEMENT_SPEED, currentPosition.getY());
            case RIGHT -> new Position(currentPosition.getX() + MOVEMENT_SPEED, currentPosition.getY());
            case IDLE -> null; //should i do something else here?? hurmm >:/
        };
    }*/