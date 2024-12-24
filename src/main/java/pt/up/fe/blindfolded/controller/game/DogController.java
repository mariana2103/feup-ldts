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
    private static boolean moving =true;

    public DogController(Room room) {
        super(room);
        List<Dog> dogs = room.getDogs();
    }

    public static void setStopped() {
        moving = false;
    };

    public static boolean isStopped() {
        return (!moving);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250 && moving) {
            for (Dog dog : getModel().getDogs()) {
                moveDog(dog);
            }
            this.lastMovement = time;
        }
    }
    public void moveDog(Dog dog) {
        Position currentPos = dog.getPosition();
        Position nextPos = getNextPosition(dog, currentPos);

        // Move the dog if the new position is valid
        if (isValidPosition(nextPos)) {
            dog.setPosition(nextPos);
            updateDogState(dog);

            // Interaction with Winston: decrease velocity if positions match
            if (getModel().getWinston().getPosition().equals(nextPos)) {
                getModel().getWinston().decreaseVelocity();
            }
        }
    }

    private Position getNextPosition(Dog dog, Position currentPos) {
        Position nextPos;
        if (dog.isMovingRight()) {
            nextPos = moveRight(dog, currentPos);
        } else {
            nextPos = moveLeft(dog, currentPos);
        }
        return nextPos;
    }

    private Position moveRight(Dog dog, Position currentPos) {
        Position nextPos = new Position(currentPos.getX() + 1, currentPos.getY());
        if (!getModel().isEmpty(nextPos) || currentPos.getX() >= dog.getRightBound()) {
            // Hit obstacle or boundary while moving right - change direction
            changeDirectionToLeft(dog);
            nextPos = new Position(currentPos.getX() - 1, currentPos.getY());  // Try moving left
        }
        return nextPos;
    }

    private Position moveLeft(Dog dog, Position currentPos) {
        Position nextPos = new Position(currentPos.getX() - 1, currentPos.getY());
        if (!getModel().isEmpty(nextPos) || currentPos.getX() <= dog.getLeftBound()) {
            // Hit obstacle or boundary while moving left - change direction
            changeDirectionToRight(dog);
            nextPos = new Position(currentPos.getX() + 1, currentPos.getY());  // Try moving right
        }
        return nextPos;
    }

    private void changeDirectionToLeft(Dog dog) {
        dog.setMovingRight(false);
        dog.setDirection(DogDirection.LEFT);
        dog.setState(new WalkingState(DogDirection.LEFT));
    }

    private void changeDirectionToRight(Dog dog) {
        dog.setMovingRight(true);
        dog.setDirection(DogDirection.RIGHT);
        dog.setState(new WalkingState(DogDirection.RIGHT));
    }

    private void updateDogState(Dog dog) {
        DogDirection direction = dog.isMovingRight() ? DogDirection.RIGHT : DogDirection.LEFT;
        dog.setState(new WalkingState(direction));
    }

    private boolean isValidPosition(Position position) {
        return position.getX() >= 0 &&
                position.getY() >= 0 &&
                position.getX() < getModel().getWidth() &&
                position.getY() < getModel().getHeight() &&
                getModel().isEmpty(position);
    }


}