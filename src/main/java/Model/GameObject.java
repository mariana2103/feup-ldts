package Model;

// Will be made abstract when actual objects start being introduced
public class GameObject extends Element {
    String name;

    // Constructor to initialize x, y, and name
    public GameObject(int x, int y, String name) {
        super(x, y); // Call the superclass constructor to set the position
        this.name = name; // Initialize the name
    }

    // Getter for the name
    public String getName() {
        return name;
    }

    // Future implementation for interactions
    public void interact() {
        // Placeholder for interaction logic
    }
}
