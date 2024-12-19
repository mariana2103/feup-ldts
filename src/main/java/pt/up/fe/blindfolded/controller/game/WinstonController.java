package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.winston.*;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;

public class WinstonController extends GameController {
    private final Winston winston;
    private static final int MOVEMENT_SPEED = 1;

    public WinstonController(Room room) {
        super(room);
        this.winston = room.getWinston();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        System.out.println("Action received: " + action); // Debug print

        switch (action) {
            case UP -> {
                moveWinston(WinstonDirection.UP);
                updateWinstonPosition(0, -MOVEMENT_SPEED);
            }
            case DOWN -> {
                moveWinston(WinstonDirection.DOWN);
                updateWinstonPosition(0, MOVEMENT_SPEED);
            }
            case LEFT -> {
                moveWinston(WinstonDirection.LEFT);
                updateWinstonPosition(-MOVEMENT_SPEED, 0);
            }
            case RIGHT -> {
                moveWinston(WinstonDirection.RIGHT);
                updateWinstonPosition(MOVEMENT_SPEED, 0);
            }
            case NONE -> {
                if (winston.getState() instanceof WalkingState) {
                    stopWinston();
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

    private void updateWinstonPosition(int deltaX, int deltaY) {
        //First get new position
        Position newPosition = new Position(
                winston.getPosition().getX() + deltaX,
                winston.getPosition().getY() + deltaY
        );
        //Is winston able to go to that position ? - through isValid Position()
        if (isValidPosition(newPosition)) {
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

    private int checkObjects(Position position) {
        int[][] directions = {
                {-1, -1}, {0, -1}, {1, -1}, // Upper row
                {1, 0}, {-1, 0},           // Sides
                {1, 1}, {0, 1}, {-1, 1}    // Lower row
        };

        for (int[] direction : directions) {
            Position adjacentPosition = new Position(
                    position.getX() + direction[0],
                    position.getY() + direction[1]
            );

            /*if (getModel().isObject(adjacentPosition)) {
                winston.setInteractable();
                return 1;
            }
            */
        }

        winston.setNotInteractable();
        return 0;
    }

    private void startVelocityRestoreTimer() {
        new Thread(() -> {
            try {
                Thread.sleep(60000); // Wait for 1 minute
                winston.increasevelocity();
            } catch (InterruptedException e) {
                e.printStackTrace();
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