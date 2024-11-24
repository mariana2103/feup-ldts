package Model;

public class InfoObject extends GameObject {
    private String lore;

    public InfoObject(int x, int y, String name,String lore) {
        super(x, y, name);
        this.lore = lore;
    }
    //future implement function to display the lore in a textbox
}
