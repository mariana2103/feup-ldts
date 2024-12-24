package pt.up.fe.blindfolded.model.game.elements.gameObjects;

public interface GameObject {
    String getInfo();

    void setInfo(String info);
    boolean isUnlocked();

    String getInfoUnlocked();

    void setInfoUnlocked(String infoUnlocked);

    void interact();

    boolean isPrinted();
    void setPrinted();

    void setUnlocked();
}

