package pt.up.fe.blindfolded.model.game.elements.winston;

//The WALKING and IDLE state classes extend this one
//Only need to know the direction for each state
public abstract class WinstonState {
    private WinstonDirection direction;

    public WinstonState(WinstonDirection direction) {
        this.direction = direction;
    }

    public WinstonDirection getDirection() {
        return direction;
    }


}

