package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.dog.IdleState;
import pt.up.fe.blindfolded.model.game.elements.dog.WalkingState;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;
import java.util.List;

public class DogController extends GameController {
    private long lastMovement;
    private final List<Dog> dogs;

    public DogController(Room room) {
        super(room);
        this.dogs = room.getDogs();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (Dog dog : getModel().getDogs()) {
                moveDog(dog);
            }
            this.lastMovement = time;
        }
    }

    private void moveDog(Dog dog) {
        Position currentPos = dog.getPosition();
        Position nextPos;

        // Check the position in front of the dog
        if (dog.isMovingRight()) {
            nextPos = new Position(currentPos.getX() + 1, currentPos.getY());
            if (!getModel().isEmpty(nextPos) || currentPos.getX() >= dog.getRightBound()) {
                // Hit obstacle or boundary while moving right - change direction
                dog.setMovingRight(false);
                dog.setDirection(DogDirection.LEFT);
                dog.setState(new WalkingState(DogDirection.LEFT));
                // Try moving left immediately
                nextPos = new Position(currentPos.getX() - 1, currentPos.getY());
            }
        } else {
            nextPos = new Position(currentPos.getX() - 1, currentPos.getY());
            if (!getModel().isEmpty(nextPos) || currentPos.getX() <= dog.getLeftBound()) {
                // Hit obstacle or boundary while moving left - change direction
                dog.setMovingRight(true);
                dog.setDirection(DogDirection.RIGHT);
                dog.setState(new WalkingState(DogDirection.RIGHT));
                // Try moving right immediately
                nextPos = new Position(currentPos.getX() + 1, currentPos.getY());
            }
        }

        // Move the dog if the new position is valid
        if (isValidPosition(nextPos)) {
            dog.setPosition(nextPos);

            // Update state to walking in current direction
            DogDirection direction = dog.isMovingRight() ? DogDirection.RIGHT : DogDirection.LEFT;
            dog.setState(new WalkingState(direction));

            // Check for Winston collision
            if (getModel().getWinston().getPosition().equals(nextPos)) {
                getModel().getWinston().decreasevelocity();
            }
        }
    }

    private boolean isValidPosition(Position position) {
        return position.getX() >= 0 &&
                position.getY() >= 0 &&
                position.getX() < getModel().getWidth() &&
                position.getY() < getModel().getHeight() &&
                getModel().isEmpty(position);
    }

    static public void setupDogPatrol(Dog dog, int leftBound, int rightBound) {
        dog.setPatrolBounds(leftBound, rightBound);
    }
}