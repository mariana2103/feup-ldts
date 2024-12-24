package pt.up.fe.blindfolded.model.game.elements.dog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.GameObject;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Leash;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class DogTest {

    private Dog dog;
    private Leash leash;

    @BeforeEach
    void setUp() {
        dog = new Dog(5, 5);  // Initialize dog at coordinates (5, 5)
        leash = new Leash(2, 2, 'L');  // Create a leash at position (2, 2)
    }

    @Test
    void testDogInitialState() {
        // Test the dog's initial state (should be walking)
        assertTrue(dog.getState() instanceof WalkingState, "The dog should initially be in the WalkingState");
    }

    @Test
    void testSetPatrolBounds() {
        // Set patrol bounds for the dog and test them
        dog.setPatrolBounds(0, 10);
        assertEquals(0, dog.getLeftBound(), "The left bound should be set to 0");
        assertEquals(10, dog.getRightBound(), "The right bound should be set to 10");
    }

    @Test
    void testDogStateChangeWithLeash() {
        // Dog should change to IdleState when interacted with a leash
        dog.interact(Arrays.asList(leash));
        assertTrue(dog.getState() instanceof IdleState, "The dog should transition to IdleState when a leash is used");
    }

    @Test
    void testDogStateChangeWithoutLeash() {
        // Dog should not change state if no leash is provided
        dog.interact(Arrays.asList());  // Pass an empty inventory
        assertTrue(dog.getState() instanceof WalkingState, "The dog should remain in WalkingState without a leash");
    }

    @Test
    void testDogMovementDirection() {
        // Test if the dog's movement direction can be set and retrieved
        dog.setDirection(DogDirection.RIGHT);
        assertEquals(DogDirection.RIGHT, dog.getDirection(), "The dog should be moving to the RIGHT");

        dog.setDirection(DogDirection.LEFT);
        assertEquals(DogDirection.LEFT, dog.getDirection(), "The dog should be moving to the LEFT");
    }

    @Test
    void testInteractWithNonLeash() {
        // Test that the dog responds appropriately if a non-leash object is interacted with
        GameObject nonLeash = new GameObject() {
            @Override
            public String getInfo() { return ""; }
            @Override
            public void setInfo(String info) {}
            @Override
            public boolean isUnlocked() { return false; }
            @Override
            public String getInfoUnlocked() { return ""; }
            @Override
            public void setInfoUnlocked(String infoUnlocked) {}
            @Override
            public void interact() {}
            @Override
            public boolean isPrinted() { return false; }
            @Override
            public void setPrinted() {}
            @Override
            public void setUnlocked() {}
        };

        dog.interact(Arrays.asList(nonLeash));
        assertTrue(dog.getState() instanceof WalkingState, "The dog should remain in WalkingState if a non-leash item is used");
    }
}
