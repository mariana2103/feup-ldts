package pt.up.fe.blindfolded.model.game.elements.dog;

import pt.up.fe.blindfolded.model.game.elements.NPC;

public class Dog extends NPC {
    private DogState currentDogState;
    private DogDirection currentDogDirection;
    private int leftBound;
    private int rightBound;
    private boolean movingRight;

    public Dog(int x, int y) {
        super(x, y);
        currentDogDirection = DogDirection.LEFT;
        currentDogState = new IdleState(currentDogDirection); // prob will be changed to walking
    }

    public void setPatrolBounds(int leftBound, int rightBound) {
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        this.movingRight = true;
    }

    //getters and setters
    public DogState getState() {
        return currentDogState;
    }
    public void setState(DogState state) {
        currentDogState = state;
    }

    public DogDirection getDirection() {
        return currentDogDirection;
    }
    public void setDirection(DogDirection direction) {
        currentDogDirection = direction;
    }

    public int getLeftBound() { return leftBound; }
    public int getRightBound() { return rightBound; }

    public boolean isMovingRight() { return movingRight; }
    public void setMovingRight(boolean movingRight) { this.movingRight = movingRight; }
}
