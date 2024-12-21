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

public class DogController extends GameController {//this should extend NPCController .. but for now i dont care
    private long lastMovement;
    private final List<Dog> dogs;

    public DogController(Room room) {
        super(room);
        this.dogs = room.getDog();

    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (Dog dog : getModel().getDog()) {
                Position nextPosition = calculateNextPosition(dog);
                moveDog(dog, nextPosition);
            }
            this.lastMovement = time;
        }

    }

    private Position calculateNextPosition(Dog dog) {
        Position currentPos = dog.getPosition();
        if (dog.isMovingRight()) {
            if (currentPos.getX() < dog.getRightBound()) {
                return new Position(currentPos.getX() + 1, currentPos.getY());
            } else {
                dog.setMovingRight(false);
                return new Position(currentPos.getX() - 1, currentPos.getY());
            }
        } else {
            if (currentPos.getX() > dog.getLeftBound()) {
                return new Position(currentPos.getX() - 1, currentPos.getY());
            } else {
                dog.setMovingRight(true);
                return new Position(currentPos.getX() + 1, currentPos.getY());
            }
        }
    }

    private void moveDog(Dog dog, Position nextPosition) {
        if (getModel().isEmpty(nextPosition)) {
            // Determine direction first
            DogDirection newDirection;
            if (nextPosition.getX() > dog.getPosition().getX()) {
                newDirection = DogDirection.RIGHT;
            } else {
                newDirection = DogDirection.LEFT;
            }

            dog.setDirection(newDirection);  // This is crucial for sprite selection
            dog.setState(new WalkingState(newDirection));
            if (isValidPosition(nextPosition)) {
                dog.setPosition(nextPosition);
            } else {
                dog.getPosition().setX(dog.getPosition().getX());
                dog.setState(new IdleState(dog.getState().getDirection()));
            }

            if (getModel().getWinston().getPosition().equals(nextPosition)) {
                getModel().getWinston().decreasevelocity();
            }
        } else {
            // For idle state, maintain current direction
            DogDirection currentDirection = dog.getDirection();
            dog.setState(new IdleState(dog.getState().getDirection()));
        }
    }

    private boolean isValidPosition(Position position) {
        // Check room boundaries
        if (position.getX() < 0 || position.getY() < 0) return false;
        if (position.getX() >= getModel().getWidth() ||
                position.getY() >= getModel().getHeight()) return false;

        // Check if position is empty or has interactable object
        return getModel().isEmpty(position);//|| getModel().isObject(position);
    }


    private void updateDogDirection(Dog dog, Position nextPosition) {
        if (nextPosition.getX() > dog.getPosition().getX()) {
            dog.setDirection(DogDirection.RIGHT);
        } else if (nextPosition.getX() < dog.getPosition().getX()) {
            dog.setDirection(DogDirection.LEFT);
        }
    }

    static public void setupDogPatrol(Dog dog, int leftBound, int rightBound) {
        dog.setPatrolBounds(leftBound, rightBound);
    }

}

