package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import pt.up.fe.blindfolded.model.game.elements.Element;

import java.util.List;

public class Lock extends Element implements GameObject {
    private char link;
    private String info;
    private String infoUnlocked;
    private boolean unlocked = false;
    private boolean printed;

    public Lock(int x, int y, char link) {
        super(x, y);
        this.link = link;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    @Override
    public boolean isUnlocked() {
        return unlocked;
    }

    @Override
    public String getInfo() {
        return this.info;
    }

    public char getLink() {
        return link;
    }

    public void setLink(char link) {
        this.link = link;
    }

    public String getInfoUnlocked() {
        return infoUnlocked;
    }

    public void setInfoUnlocked(String infoUnlocked) {
        this.infoUnlocked = infoUnlocked;
    }

    public void setUnlocked() {
        this.unlocked = true;
    }
    @Override
    public void interact() {
        interact(null);
    }

    public void interact(List<GameObject> inventory) {
        if (!isUnlocked()) {
            for (GameObject item : inventory) {
                if (item instanceof Key key) { // Check if the item is an instance of Key
                    if (key.getLink() == this.getLink()) { // Compare the links
                        setUnlocked(); // Unlock if links match
                        break; // Exit the loop after unlocking
                    }
                }
            }
        }
    }
    @Override
    public boolean isPrinted() {
        return printed;
    }

    @Override
    public void setPrinted() {
        printed = true;
    }

}
