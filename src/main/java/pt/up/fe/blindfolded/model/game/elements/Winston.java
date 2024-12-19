package pt.up.fe.blindfolded.model.game.elements;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;

import java.util.ArrayList;
import java.util.List;


public class Winston extends Element {

    private  int velocity;
    private boolean interactable = false;
    private static List<Object> inventory = new ArrayList<>();

    public Winston(int x, int y) {
        super(x, y);
        setVelocity(2);
    }

    public void decreasevelocity() {
        this.velocity -- ;
    }

    public void increasevelocity() {
        this.velocity ++;
    }

    public boolean isInteractable() {
        return interactable;
    }
    public void setInteractable() {
        this.interactable = true;
    }

    public void setNotInteractable() {
        this.interactable = false;
    }


        public void reversePosition(GUI.ACTION action,int height, int width) {
            int newX = position.getX();
            int newY = position.getY();

            switch (action) {
                case RIGHT:
                    newX = 0;  // Move to the leftmost position in the new room
                    break;
                case LEFT:
                    newX = width - 1;  // Move to the rightmost position in the new room
                    break;
                case UP:
                    newY = height - 1;  // Move to the bottommost position in the new room
                    break;
                case DOWN:
                    newY = 0;  // Move to the topmost position in the new room
                    break;
            }

            this.position = new Position(newX, newY);
        }

    public int getVelocity() {
        return velocity;
    }

    public void setVelocity(int velocity) {
        this.velocity = velocity;
    }

    public void addInventory(Key key) {
        inventory.add(key);
    }
    public Character getCharacter() {
        return 'W';
    }
}


