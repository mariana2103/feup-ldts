package Model;

public class MovableObject extends GameObject {
    public MovableObject(int x, int y, String name) {
        super(x, y, name);
    }

    public void move(int dx, int dy){
        //to implement on further subclasses
    }
}

