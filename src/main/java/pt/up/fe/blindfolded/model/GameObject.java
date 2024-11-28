package pt.up.fe.blindfolded.model;

//will be made abstract when actual objects start being introduced
public class GameObject extends Element  {
    String name;

    public GameObject(int x, int y, String name) {
        super(x,y);
        this.name = name;
    }
    public String getName() {
        return name;
    }

    //future implementation
    public void activate() {} //
    /*when the player walks past an object he can choose
    to interact with it by pressing E and "activating" that object, or not
     */
}
