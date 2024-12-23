package pt.up.fe.blindfolded.model.game.elements.gameObjects;

import pt.up.fe.blindfolded.model.game.elements.Element;

public class InfoObject extends Element implements GameObject {
    private String info;

    public InfoObject(int x, int y) {
        super(x,y);
    }
    public void setInfo(String info) {
        this.info = info;
    }

    @Override
    public boolean isUnlocked() {
        return false;
    }

    @Override
    public String getInfoUnlocked() {
        return "";
    }

    @Override
    public void setInfoUnlocked(String infoUnlocked) {

    }

    @Override
    public String getInfo() {
        return this.info;
    }

    @Override
    public void interact() {
    }

}
