package pt.up.fe.blindfolded.model.game.elements.gameObjects;

public class ObjectFactoryParams {
    public final char type;
    public final int x;
    public final int y;
    public final char link;
    public final String info;
    public final String infoUnlocked;

    public ObjectFactoryParams(char type, int x, int y, char link, String info, String infoUnlocked) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.link = link;
        this.info = info;
        this.infoUnlocked = infoUnlocked;
    }
}