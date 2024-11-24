package Model;

public abstract class GameObject extends Element  {
    String name;

    public GameObject(int x, int y) {
        super(x,y);
        name = name;
    }
    public String getName() {
        return name;
    }

    public void interact() {} //different types of interaction for different types of objects
}
