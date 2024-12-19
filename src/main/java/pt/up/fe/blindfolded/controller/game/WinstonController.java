package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.room.Room;

public class WinstonController extends GameController {
    public WinstonController(Room room) {
        super(room);
    }

    public void moveWinstonLeft() {
        moveWinston(getModel().getWinston().getPosition().getLeft());
    }

    public void moveWinstonRight() {
        moveWinston(getModel().getWinston().getPosition().getRight());
    }

    public void moveWinstonUp() {
        moveWinston(getModel().getWinston().getPosition().getUp());
    }

    public void moveWinstonDown() {
        moveWinston(getModel().getWinston().getPosition().getDown());
    }

    private void moveWinston(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getWinston().setPosition(position);
            if (getModel().isNPC(position)) {
                getModel().getWinston().decreasevelocity();
                startVelocityRestoreTimer();
            }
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


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (action == GUI.ACTION.UP) moveWinstonUp();
        if (action == GUI.ACTION.RIGHT) moveWinstonRight();
        if (action == GUI.ACTION.DOWN) moveWinstonDown();
        if (action == GUI.ACTION.LEFT) moveWinstonLeft();
    }
}