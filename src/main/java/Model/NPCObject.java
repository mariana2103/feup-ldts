package Model;

public class NPCObject extends GameObject {
    public NPCObject(int x, int y, String name) {
        super(x, y, name);
    }

    public void move(int dx, int dy){
        //to implement on further subclasses
    }
}

