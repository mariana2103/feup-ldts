package pt.up.fe.blindfolded.model.game.elements;

public class Winston extends Element {

    private  int velocity;
    private boolean interactable;

    public Winston(int x, int y) {
        super(x, y);
        velocity = 2;
    }

    public int getVelocity() {
        return this.velocity;
    }

    public void setVelocity(int velocity) {
        this.velocity = velocity;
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
}

