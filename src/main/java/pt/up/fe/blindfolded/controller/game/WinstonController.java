package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.room.Room;

public class WinstonController extends GameController {

    private static final int MOVE_DELAY_MS = 300; // Delay between Winston movements
    private boolean isSlowedDown = false; // Flag to check if Winston is slowed down
    private long lastMoveTime = 0; // Time of the last Winston movement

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
            // If there is an NPC in the position, slow Winston down
            if (getModel().isNPC(position)) {
                if (!isSlowedDown) {
                    isSlowedDown = true; // Set the slowness flag
                    startSlownessTimer();
                }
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
    private void startSlownessTimer() {
        new Thread(() -> {
            try {
                Thread.sleep(6000); // Wait for 1 minute (60,000 milliseconds)
                isSlowedDown = false; // Restore velocity
            } catch (InterruptedException e) {
                e.printStackTrace(); // Handle interrupted exception
            }
        }).start();
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        // Get current time
        long currentTime = System.currentTimeMillis();

        // Check if enough time has passed since the last movement, and if Winston is slowed down
        if (isSlowedDown) {
            // If not enough time has passed since last move, don't process the input
            if (currentTime - lastMoveTime < MOVE_DELAY_MS) {
                return; // Prevent the action from proceeding until the delay is over
            }
        }


        if (action == GUI.ACTION.UP) moveWinstonUp();
        if (action == GUI.ACTION.RIGHT) moveWinstonRight();
        if (action == GUI.ACTION.DOWN) moveWinstonDown();
        if (action == GUI.ACTION.LEFT) moveWinstonLeft();

        lastMoveTime = currentTime;
    }
}