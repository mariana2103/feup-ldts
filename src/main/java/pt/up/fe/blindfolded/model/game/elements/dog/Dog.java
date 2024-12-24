package pt.up.fe.blindfolded.model.game.elements.dog;

import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Leash;

import java.util.List;

public class Dog extends NPC implements GameObject {
    private DogState currentDogState;
    private DogDirection currentDogDirection;
    private int leftBound;
    private int rightBound;
    private boolean movingRight;
    private boolean printed;

    public Dog(int x, int y) {
        super(x, y);
        currentDogState = new WalkingState(currentDogDirection); // prob will be changed to walking
    }

    public void setPatrolBounds(int leftBound, int rightBound) {
        this.leftBound = leftBound;
        this.rightBound = rightBound;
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

    public int getLeftBound() {
        return leftBound;
    }

    public int getRightBound() {
        return rightBound;
    }

    public boolean isMovingRight() {
        return movingRight;
    }

    public void setMovingRight(boolean movingRight) {
        this.movingRight = movingRight;
    }

    @Override
    public String getInfo() {
        return "";
    }

    @Override
    public void setInfo(String info) {

    }

    @Override
    public boolean isUnlocked() {
        return false;
    }

    @Override
    public String getInfoUnlocked() {
        return "";
    }

    @Override
    public void setInfoUnlocked(String infoUnlocked) {

    }

    @Override
    public void interact() {
        interact(null);
    }

    @Override
    public boolean isPrinted() {
        return printed;
    }

    @Override
    public void setPrinted() {
        printed = true;
    }

    @Override
    public void setUnlocked() {

    }

    public void interact(List<GameObject> inventory) {
        // If this object is already a Dog, no need for pattern matching
        if (this instanceof Dog) {
            for (GameObject item : inventory) {
                // Check if the item in the inventory is a leash
                if (item instanceof Leash) {
                    this.setState(new IdleState(currentDogState.getDirection())); // Change the dog's state to idle
                    System.out.println("The dog has been calmed using the leash!");
                    return; // Exit after making the dog idle
                }
            }
            System.out.println("The dog remains active. You need a leash to calm it.");
        } else {
            System.out.println("Interaction not supported for this object.");
        }
    }


}
