package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Leash;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Lock;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.model.game.room.RoomRender;
import pt.up.fe.blindfolded.states.GamePlayState;

import java.awt.*;
import java.io.IOException;


public class WinstonController extends GameController {
    private final Winston winston;
    private static final int NORMAL_SPEED = 1;
    private Position lastValidPosition;
    private boolean isNearDog;
    private int moveCounter = 0;
    private static final int MOVE_THRESHOLD = 20; // ONLY MOVE EVRY 21 INPUTS WHN NEAR DOG

    public WinstonController(Room room) {
        super(room);
        this.winston = room.getWinston();
        this.isNearDog = false;
        this.lastValidPosition = winston.getPosition();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException, FontFormatException {
        updateDogProximity();

        if (!hasInfoObject(getModel().getWinston().getPosition())) {
            getModel().getWinston().setNoInformation();
        }

        if (isNearDog || !(DogController.isStoped())) {
            moveCounter++;
        } else {
            moveCounter = 0;
            lastValidPosition = winston.getPosition(); // Update last valid position when not near dog
        }

        switch (action) {
            case UP -> {
                moveWinston(WinstonDirection.UP);
                if (DogController.isStoped() || !isNearDog || moveCounter >= MOVE_THRESHOLD) {
                    updateWinstonPosition(0, -NORMAL_SPEED, action, game);
                    moveCounter = 0;
                } else {
                    handleDogClash();
                }
                winston.setNoInteracted();
            }
            case DOWN -> {
                moveWinston(WinstonDirection.DOWN);
                if (DogController.isStoped() || !isNearDog || moveCounter >= MOVE_THRESHOLD) {
                    updateWinstonPosition(0, NORMAL_SPEED, action, game);
                    moveCounter = 0;
                }else {
                    handleDogClash();
                }
                winston.setNoInteracted();
            }
            case LEFT -> {
                moveWinston(WinstonDirection.LEFT);
                if (DogController.isStoped() || !isNearDog || moveCounter >= MOVE_THRESHOLD) {
                    updateWinstonPosition(-NORMAL_SPEED, 0, action, game);
                    moveCounter = 0;
                }else {
                    handleDogClash();
                }
                winston.setNoInteracted();
            }
            case RIGHT -> {
                moveWinston(WinstonDirection.RIGHT);
                if (DogController.isStoped() || !isNearDog || moveCounter >= MOVE_THRESHOLD) {
                    updateWinstonPosition(NORMAL_SPEED, 0, action, game);
                    moveCounter = 0;
                }else {
                    handleDogClash();
                }
                winston.setNoInteracted();
            }
            case NONE -> {
                    if (winston.getState() instanceof WalkingState) {
                        stopWinston();
                    }
            }
            case INTERACT -> {
                handleInteraction();
            }
        }
            checkObjects(winston.getPosition());
    }

    //WINSTON AND POSITION #################################################
     private void moveWinston (WinstonDirection direction){
         //moveWinston() is only responsible for updating state and direction, no Position is managed here
         winston.setDirection(direction);
         winston.setState(new WalkingState(direction));
     }

     private void stopWinston () {
         WinstonDirection currentDir = winston.getCurrentDirection();
         winston.setState(new IdleState(currentDir));
     }

     private void updateWinstonPosition ( int deltaX, int deltaY, GUI.ACTION action, Game game) throws
     IOException, FontFormatException {
         //First get new position
         Position newPosition = new Position(
                 winston.getPosition().getX() + deltaX,
                 winston.getPosition().getY() + deltaY
         );
         if (getModel().isDoor(newPosition) != null) {
             winston.setPosition(newPosition);
             winston.reversePosition(action, newPosition, getModel().getWidth(), getModel().getHeight());
             game.setState(new GamePlayState(new RoomRender(getModel().isDoor(newPosition).getFileName()).createRoom(), game.getSpriteLoader()));
         }

         //Is winston able to go to that position ? - through isValid(and ismpty()) Position()
         else if (isValidPosition(newPosition)) {
             winston.setPosition(newPosition);
         }
     }

     private boolean isValidPosition (Position position){
         // Check room boundaries
         if (position.getX() < 0 || position.getY() < 0) return false;
         if (position.getX() >= getModel().getWidth() ||
                 position.getY() >= getModel().getHeight()) return false;

         // Check if position is empty or has interactable object
         return getModel().isEmpty(position);//|| getModel().isObject(position);
     }

     //OBJECT AND INTERABILITY ####################################################
     private GameObject checkObjects (Position position){
         int[][] directions = {

                 {-1, -1}, {0, -1}, {1, -1}, // Upper row
                 {1, 0}, {0, 0}, {-1, 0},  // Sides
                 {1, 1}, {0, 1}, {-1, 1}   // Lower row
         };

         for (int[] direction : directions) {
             Position adjacentPosition = new Position(
                     position.getX() + direction[0],
                     position.getY() + direction[1]
             );

             // Check if there is a Object at the adjacent position
             if (getModel().isObject(adjacentPosition)) {
                 getModel().getWinston().setInteractable();
                 return getModel().getObject(adjacentPosition);

             }
         }
         getModel().getWinston().setNotInteractable();
         return null;
     }

     private boolean hasInfoObject (Position position){
         int[][] directions = {

                 {-1, -1}, {0, -1}, {1, -1}, // Upper row
                 {1, 0}, {0, 0}, {-1, 0},  // Sides
                 {1, 1}, {0, 1}, {-1, 1}   // Lower row
         };
         for (int[] direction : directions) {
             Position adjacentPosition = new Position(
                     position.getX() + direction[0],
                     position.getY() + direction[1]
             );

             // Check if there is a Object at the adjacent position
             if (getModel().getInfoObject(adjacentPosition) != null) {
                 getModel().getWinston().setInformation(getModel().getInfoObject(adjacentPosition).getInfo());
                 return true;

             }
         }
         return false;
     }

     private void handleInteraction () {
        if (isNearDog) {
            checkLeash();
        }
         GameObject interactable = checkObjects(getModel().getWinston().getPosition());
         if (interactable != null) {
             winston.setInteracted(interactable);
             if (interactable.isUnlocked()){
                 interactable.setPrinted();
             }
             winston.setInfo(interactable.getInfo());
             winston.setInfoUnlocked(interactable.getInfoUnlocked());
             interactable.setUnlocked();
             if (!(interactable instanceof Lock)) {
                 winston.addInventory(interactable);

             }

         }
     }

    private void checkLeash() {
        // Iterate over each object in the inventory
        for (GameObject object : winston.getInventory()) {
            // Check if the object is an instance of the Leash class
            if (object instanceof Leash) {
                object.interact();
                DogController.setStoped();
            }
        }
    }

    //DOG CLASH ###################################################
     private void handleDogClash () {
         Position currentPos = winston.getPosition();

         // Move Winston back along the -y axis
         Position newPos = new Position(currentPos.getX(), currentPos.getY() + 3);

         // Ensure the new position is valid
         if (isValidPosition(newPos)) {
             winston.setPosition(newPos);
         }
     }

     private void updateDogProximity () {
         Position currentPos = winston.getPosition();
         isNearDog = false;

         // Check in a 3x3 area around Winston
         for (int dx = -1; dx <= 1; dx++) {
             for (int dy = -1; dy <= 1; dy++) {
                 if (dx == 0 && dy == 0) continue;

                 Position checkPos = new Position(
                         currentPos.getX() + dx,
                         currentPos.getY() + dy
                 );

                 if (getModel().isDog(checkPos) != null) {
                     isNearDog = true;
                     return;
                 }
             }
         }
     }
}

