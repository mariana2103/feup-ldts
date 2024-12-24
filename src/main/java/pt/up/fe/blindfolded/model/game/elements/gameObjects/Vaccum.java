package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import pt.up.fe.blindfolded.model.game.elements.Element;

public class Vaccum extends Element implements GameObject  {
    private char link;
    private String info;
    private String infoUnlocked;
    private boolean unlocked = false;

    private boolean printed;

    public Vaccum(int x, int y, char link) {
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

    public void setUnlocked() {
        unlocked = true;
    }

    public void setLocked() {
        unlocked = false;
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
