package Model;

//will be made abstract when actual objects start being introduced
public class GameObject extends Element  {
    String name;

    public GameObject(int x, int y) {
        super(x,y);
        this.name = name;
    }
    public String getName() {
        return name;
    }

    //future implementation
    public void interact() {} //different types of interaction for different types of objects
}
