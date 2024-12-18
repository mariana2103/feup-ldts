package pt.up.fe.blindfolded.model.game.elements.winston;

public abstract class WinstonState {
    private WinstonDirection direction;

    public WinstonState(WinstonDirection direction) {
        this.direction = direction;
    }

    public WinstonDirection getDirection() {
        return direction;
    }
}

