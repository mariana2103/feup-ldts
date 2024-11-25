package pt.up.fe.blindfolded.model.game.elements;

public class InfoObject extends Object {
    private String lore;

    public InfoObject(int x, int y,String lore) {
        super(x, y);
        this.lore = lore;
    }

    public void setLore(String s) {
        this.lore = s;
    }

    public String getLore() {
        return this.lore;
    }
}
