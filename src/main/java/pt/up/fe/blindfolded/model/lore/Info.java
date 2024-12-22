package pt.up.fe.blindfolded.model.lore;


public class Info {
    private String lore;
    private static int page = 0;

    public Info() {
        page++;
    }
    public void setLore(String lore){
        this.lore = lore;
    }
    public String getLore() {
        return this.lore;
    }
    public int getPage(){
        return page;
    }
}
