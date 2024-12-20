package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.ghost.AliveState;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.ghost.GhostDirection;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;
import java.util.List;

public class GhostController extends GameController {

    private long lastMovement;
    private final List<Ghost> ghosts;

    public GhostController(Room room) {
        super(room);
        this.ghosts = room.getGhost();

    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (Ghost ghost : getModel().getGhost()) {
                Position nextPosition = calculateNextPosition(ghost);
                moveGhost(ghost, nextPosition);
            }
            this.lastMovement = time;
        }

    }

    private Position calculateNextPosition(Ghost ghost) {
        Position currentPos = ghost.getPosition();
        // Horizontal movement
        if (ghost.isMovingRight()) {
            if (currentPos.getX() < ghost.getRightBound()) {
                currentPos = new Position(currentPos.getX() + 1, currentPos.getY());
            } else {
                ghost.setMovingRight(false);
                currentPos = new Position(currentPos.getX() - 1, currentPos.getY());
            }
        } else {
            if (currentPos.getX() > ghost.getLeftBound()) {
                currentPos = new Position(currentPos.getX() - 1, currentPos.getY());
            } else {
                ghost.setMovingRight(true);
                currentPos = new Position(currentPos.getX() + 1, currentPos.getY());
            }
        }

        // Vertical movement
        if (ghost.isMovingUp()) {
            if (currentPos.getY() > ghost.getUpperBound()) {
                currentPos = new Position(currentPos.getX(), currentPos.getY() - 1);
            } else {
                ghost.setMovingUp(false);
                currentPos = new Position(currentPos.getX(), currentPos.getY() + 1);
            }
        } else {
            if (currentPos.getY() < ghost.getLowerBound()) {
                currentPos = new Position(currentPos.getX(), currentPos.getY() + 1);
            } else {
                ghost.setMovingUp(true);
                currentPos = new Position(currentPos.getX(), currentPos.getY() - 1);
            }
        }

        return currentPos;
    }

    private void moveGhost(Ghost ghost, Position nextPosition) {
        if (getModel().isEmpty(nextPosition)) {
            // Determine direction first
            GhostDirection newDirection;
            if (nextPosition.getX() > ghost.getPosition().getX()) {
                newDirection = GhostDirection.RIGHT;
            } else {
                newDirection = GhostDirection.LEFT;
            }

            ghost.setDirection(newDirection);  // This is crucial for sprite selection
            ghost.setState(new AliveState(newDirection));
            ghost.setPosition(nextPosition);

            if (getModel().getWinston().getPosition().equals(nextPosition)) {
                getModel().getWinston().decreasevelocity();
            }
        } else {
            // For idle state, maintain current direction
            GhostDirection currentDirection = ghost.getDirection();
            ghost.setState(new AliveState(ghost.getState().getDirection()));
        }
    }


    private void updateGhostDirection(Ghost ghost, Position nextPosition) {
        if (nextPosition.getX() > ghost.getPosition().getX()) {
            ghost.setDirection(GhostDirection.RIGHT);
        } else if (nextPosition.getX() < ghost.getPosition().getX()) {
            ghost.setDirection(GhostDirection.LEFT);
        }
    }

    static public void setupGhostPath(Ghost ghost, int leftBound, int rightBound, int upperBound, int lowerBound) {
        ghost.setPathBounds(leftBound, rightBound, upperBound, lowerBound);
    }
}