package pt.up.fe.blindfolded.model.game.elements.dog;

import pt.up.fe.blindfolded.model.game.elements.NPC;

public class Dog extends NPC {
    private DogState currentDogState;
    private DogDirection currentDogDirection;

    public Dog(int x, int y) {
        super(x, y);
        currentDogDirection = DogDirection.LEFT;
        currentDogState = new IdleState(currentDogDirection); // prob will be changed to walking
    }

    public DogState getState() {
        return currentDogState;
    }
    public DogDirection getDirection() {
        return currentDogDirection;
    }
}