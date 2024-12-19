package pt.up.fe.blindfolded.model.game.elements.winston;

import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.Tile;

public class Winston extends Element {
    private  int velocity;
    private boolean interactable;
    private WinstonState currentState; //State is IDLE or WALKING
    private WinstonDirection currentDirection;//Direction is RIGHT, LEFT, UP OR DOWN
    private Tile underneathTile;

    //Constructs an initial idle winston
    public Winston(int x, int y) {
        super(x, y);
        velocity = 2;
        currentDirection = WinstonDirection.DOWN;
        currentState = new IdleState(getCurrentDirection());
    }

    //setters and getters
    public void setState(WinstonState state) {
        this.currentState = state;
    }

    public void setDirection(WinstonDirection direction) {
        this.currentDirection = direction;
        /*if (this.currentState instanceof IdleState) {
            this.currentState = new IdleState(direction);
        } else if (this.currentState instanceof WalkingState) {
            this.currentState = new WalkingState(direction);
        }*/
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
}

