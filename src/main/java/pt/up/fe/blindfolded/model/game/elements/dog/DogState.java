package pt.up.fe.blindfolded.model.game.elements.dog;

public abstract class DogState {
    private DogDirection direction;

    public DogState(DogDirection direction) {
        this.direction = direction;
    }

    public DogDirection getDirection() {
        return direction;
    }
}
