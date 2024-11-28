package pt.up.fe.blindfolded.model;

public class InfoObject extends GameObject {
    private String lore;

    public InfoObject(int x, int y, String name,String lore) {
        super(x, y, name);
        this.lore = lore;
    }

    public void setLore(String s) {
        this.lore = s;
    }

    public String getLore() {
        return this.lore;
    }
}
