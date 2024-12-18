package pt.up.fe.blindfolded.model.game.elements.winston;

import pt.up.fe.blindfolded.model.game.elements.Element;

public class Winston extends Element {
    private  int velocity;
    private boolean interactable;
    private WinstonState currentState;
    private WinstonDirection currentDirection;


    //creates/constructs an idle winston
    public Winston(int x, int y) {
        super(x, y);
        velocity = 2;
        currentDirection = WinstonDirection.IDLE;
        currentState = new IdleState(currentDirection);
    }

    //setters and getters for STATE AND DIRECTION
    public void setState(WinstonState state) {
        this.currentState = state;
        this.currentDirection = state.getDirection();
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

