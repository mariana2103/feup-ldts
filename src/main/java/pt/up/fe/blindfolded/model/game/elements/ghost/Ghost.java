package pt.up.fe.blindfolded.model.game.elements.ghost;

import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.ghost.AliveState;


public class Ghost extends NPC {
    private GhostState currentGhostState;
    private GhostDirection currentGhostDirection;
    private int leftBound;
    private int rightBound;
    private int upperBound;
    private int lowerBound;
    private boolean movingRight;
    private boolean movingUp;
    private boolean fullyVanished = false;

    public Ghost(int x, int y) {

        super(x, y);
        currentGhostDirection = GhostDirection.LEFT;
        currentGhostState = new AliveState(currentGhostDirection);
    }

    public void setPathBounds(int leftBound, int rightBound, int upperBound, int lowerBound) {
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        this.upperBound = upperBound;
        this.lowerBound = lowerBound;
        this.movingRight = true;
        this.movingUp = false;
    }

    public GhostState getState() {
        return currentGhostState;
    }
    public void setState(GhostState state) {
        currentGhostState = state;
    }
    public GhostDirection getDirection() {
        return currentGhostDirection;
    }
    public void setDirection(GhostDirection direction) {
        currentGhostDirection = direction;
    }

    public boolean isMovingRight() { return movingRight; }
    public void setMovingRight(boolean movingRight) { this.movingRight = movingRight; }

    public boolean isMovingUp() { return movingUp; }
    public void setMovingUp(boolean movingUp) { this.movingUp = movingUp; }

    public boolean isFullyVanished() {
        return fullyVanished;
    }

    public int getLeftBound() { return leftBound; }
    public int getRightBound() { return rightBound; }
    public int getUpperBound() { return upperBound; }
    public int getLowerBound() { return lowerBound; }

    public void setFullyVanished(boolean fullyVanished) {
        this.fullyVanished = fullyVanished;
    }

    static public void setupGhostPath(Ghost ghost, int leftBound, int rightBound, int upperBound, int lowerBound) {
        ghost.setPathBounds(leftBound, rightBound, upperBound, lowerBound);
    }

}
