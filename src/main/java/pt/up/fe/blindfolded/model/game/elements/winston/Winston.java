package pt.up.fe.blindfolded.model.game.elements.winston;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.GameObject;
import pt.up.fe.blindfolded.model.game.elements.Key;
import pt.up.fe.blindfolded.model.lore.Info;

import java.util.ArrayList;
import java.util.List;

public class Winston extends Element {
    private  int velocity;
    private boolean interactable = false;
    private static List<GameObject> inventory = new ArrayList<>();
    private WinstonState currentState; //State is IDLE or WALKING
    private WinstonDirection currentDirection;//Direction is RIGHT, LEFT, UP OR DOWN
    private String interacted = null;
    private String info = null;

    //Constructs an initial idle winston
    public Winston(int x, int y) {
        super(x, y);
        velocity = 2;
        currentDirection = WinstonDirection.UP;
        currentState = new IdleState(getCurrentDirection());
    }

    //setters and getters
    public void setState(WinstonState state) {
        this.currentState = state;
    }

    public void setDirection(WinstonDirection direction) {
        this.currentDirection = direction;
    }

    public WinstonState getState() {
        return currentState;
    }

    public WinstonDirection getCurrentDirection() {
        return currentDirection;
    }

    ///////////////////////////////////////////////////////////
    //VELOCITY RELATED METHODS
    //getter and setter
    public int getVelocity() {
        return this.velocity;
    }

    public void setVelocity(int velocity) {
        this.velocity = velocity;
    }

    //increase and decrease velocity
    public void decreasevelocity() {
        this.velocity -- ;
    }

    public void increasevelocity() {
        this.velocity ++;
    }

    ///////////////////////////////////////////////////////////
    //INTERACTABLE-RELATED METHODS

    public boolean isInteractable() {
        return interactable;
    }

    public void setInteractable() {
        this.interactable = true;
    }
    public void setNotInteractable() {
        this.interactable = false;
    }


    public void addInventory(Key key) {
        inventory.add(key);
    }
    public Character getCharacter() {
        return 'W';
    }


    public void reversePosition(GUI.ACTION direction, Position position, int width, int height) {
        int newX = position.getX();
        int newY = position.getY();

        switch (direction) {
            case RIGHT:
                newX = width - newX;  // Move to the leftmost position in the new room
                break;
            case LEFT:
                newX = width - (2 + newX);  // Move to the rightmost position in the new room
                break;
            case UP:
                newY = height - 4;  // Move to the bottommost position in the new room
                break;
            case DOWN:
                newY = 1;  // Move to the topmost position in the new room
                break;
        }

        this.position = new Position(newX, newY);
    }

    public void setNoInteracted() {
        this.interacted = null;  // Assuming 'interacted' is a boolean property
    }
    public void setInteracted(String info) {
        this.interacted = info;  // Assuming 'interacted' is a boolean property
    }
    public String isInteracted() {

        return this.interacted;  // Assuming 'interacted' is a boolean property
    }

    public String hasInfo() {
        return this.info;
    }
    public void setInfo(String info) {
        this.info = info;
    }
    public void setNoInfo() {
        this.info = null;
    }
}

