package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import pt.up.fe.blindfolded.model.game.elements.Element;

public class Leash extends Element implements GameObject {
    private char link;
    private String info;
    private String infoUnlocked;
    private boolean used = false;

    public Leash(int x, int y, char link) {
        super(x, y);
        this.link = link;
    }

    @Override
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
        return "";
    }


    @Override
    public String getInfoUnlocked() {
        return "";
    }

    @Override
    public void setInfoUnlocked(String infoUnlocked) {}

    @Override
    public void interact() {
        if (!isUnlocked()) {
            setUnlocked();
        }
    }
}
