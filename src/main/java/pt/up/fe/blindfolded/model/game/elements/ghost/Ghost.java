package pt.up.fe.blindfolded.model.game.elements.ghost;

import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.ghost.AliveState;


public class Ghost extends NPC {
    private GhostState currentGhostState;
    private GhostDirection currentGhostDirection;
    private boolean fullyVanished = false;

    public Ghost(int x, int y) {

        super(x, y);
        currentGhostDirection = GhostDirection.LEFT;
        currentGhostState = new AliveState(currentGhostDirection);;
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
    public boolean isFullyVanished() {
        return fullyVanished;
    }

    public void setFullyVanished(boolean fullyVanished) {
        this.fullyVanished = fullyVanished;
    }


}
