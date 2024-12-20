package pt.up.fe.blindfolded.model.game.elements.ghost;


public abstract class GhostState {
    private GhostDirection direction;

    public GhostState(GhostDirection direction) {
        this.direction = direction;
    }

    public GhostDirection getDirection() {
        return direction;
    }
}
