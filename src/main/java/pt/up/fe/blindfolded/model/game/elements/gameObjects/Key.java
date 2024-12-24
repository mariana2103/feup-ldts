package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import pt.up.fe.blindfolded.model.game.elements.Element;

public class Key extends Element implements GameObject {
    private char link;
    private String info;
    private String infoUnlocked;
    private boolean used = false;
    private boolean printed;

    public Key(int x, int y, char link) {
        super(x, y);
        this.link = link;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    @Override
    public boolean isUnlocked() {
        return used;
    }
    public void setUnlocked() {
        used = true;
    }
    public void setLocked() {
        used = false;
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
    @Override
    public String getInfoUnlocked() {
        return infoUnlocked;
    }
    @Override
    public void setInfoUnlocked(String infoUnlocked) {
        this.infoUnlocked = infoUnlocked;
    }

    @Override
    public void interact() {
        if(!isUnlocked()){
            setUnlocked();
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
