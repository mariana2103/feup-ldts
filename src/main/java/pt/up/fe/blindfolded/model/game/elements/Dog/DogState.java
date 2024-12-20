package pt.up.fe.blindfolded.model.game.elements.Dog;

import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;

public abstract class DogState {
    private DogDirection direction;

    public DogState(DogDirection direction) {
        this.direction = direction;
    }

    public DogDirection getDirection() {
        return direction;
    }
}
