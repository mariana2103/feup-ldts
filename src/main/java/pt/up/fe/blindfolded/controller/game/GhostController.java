package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.ghost.AliveState;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.ghost.GhostDirection;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GhostController extends GameController {
    private long lastMovement;
    private final List<Ghost> ghosts;
    private final Map<Ghost, Double> ghostAngles = new HashMap<>();
    private final double angleStep = Math.PI / 16;

    public GhostController(Room room) {
        super(room);
        this.ghosts = room.getGhost();
        // Initialize angles for each ghost
        for (Ghost ghost : ghosts) {
            ghostAngles.put(ghost, 0.0);
        }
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

    Position calculateNextPosition(Ghost ghost) {
        Position currentPos = ghost.getPosition();
        Position center = new Position(
                (ghost.getLeftBound() + ghost.getRightBound()) / 2,
                (ghost.getUpperBound() + ghost.getLowerBound()) / 2
        );

        double currentAngle = ghostAngles.get(ghost);
        Position nextPos = calculatePositionAtAngle(ghost, center, currentAngle + angleStep);

        // If next position is blocked, try different directions until we find a valid one
        int attempts = 0;
        while (!isValidPosition(nextPos) && attempts < 4) {
            // Reverse direction and try a different angle
            currentAngle += Math.PI / 2;  // Try 90-degree turns
            nextPos = calculatePositionAtAngle(ghost, center, currentAngle);
            attempts++;
        }

        // Update the ghost's angle for next movement
        ghostAngles.put(ghost, currentAngle);

        // Update ghost direction based on movement
        updateGhostDirection(ghost, currentPos, nextPos);

        return nextPos;
    }

    private Position calculatePositionAtAngle(Ghost ghost, Position center, double angle) {
        int radiusX = (ghost.getRightBound() - ghost.getLeftBound()) / 2;
        int radiusY = (ghost.getLowerBound() - ghost.getUpperBound()) / 2;

        int nextX = center.getX() + (int) Math.round(radiusX * Math.cos(angle));
        int nextY = center.getY() + (int) Math.round(radiusY * Math.sin(angle));

        return new Position(nextX, nextY);
    }

    void updateGhostDirection(Ghost ghost, Position currentPos, Position nextPos) {
        if (nextPos.getX() > currentPos.getX()) {
            ghost.setDirection(GhostDirection.RIGHT);
        } else if (nextPos.getX() < currentPos.getX()) {
            ghost.setDirection(GhostDirection.LEFT);
        } else if (nextPos.getY() > currentPos.getY()) {
            ghost.setDirection(GhostDirection.DOWN);
        } else {
            ghost.setDirection(GhostDirection.UP);
        }
    }

    void moveGhost(Ghost ghost, Position nextPosition) {
        if (isValidPosition(nextPosition)) {
            ghost.setState(new AliveState(ghost.getDirection()));
            ghost.setPosition(nextPosition);

            if (getModel().getWinston().getPosition().equals(nextPosition)) {
                getModel().getWinston().decreaseVelocity();
            }
        } else {
            ghost.setState(new AliveState(ghost.getDirection()));
        }
    }

    private boolean isValidPosition(Position position) {
        return position.getX() >= 0 &&
                position.getY() >= 0 &&
                position.getX() < getModel().getWidth() &&
                position.getY() < getModel().getHeight() &&
                getModel().isEmpty(position);
    }

    public long getLastMovement() {
        return lastMovement;
    }
}