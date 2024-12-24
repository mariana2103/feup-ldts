package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testConstructorAndGetters() {
        Position position = new Position(5, 10);

        // Test constructor and getter methods
        assertEquals(5, position.getX());
        assertEquals(10, position.getY());
    }

    @Test
    void testSetters() {
        Position position = new Position(5, 10);

        // Test setters and ensure the values are updated
        position.setX(8);
        position.setY(12);

        assertEquals(8, position.getX());
        assertEquals(12, position.getY());
    }

    @Test
    void testGetLeft() {
        Position position = new Position(5, 10);

        // Test getting the position to the left
        Position left = position.getLeft();
        assertEquals(new Position(4, 10), left);
    }

    @Test
    void testGetRight() {
        Position position = new Position(5, 10);

        // Test getting the position to the right
        Position right = position.getRight();
        assertEquals(new Position(6, 10), right);
    }

    @Test
    void testGetUp() {
        Position position = new Position(5, 10);

        // Test getting the position upwards
        Position up = position.getUp();
        assertEquals(new Position(5, 9), up);
    }

    @Test
    void testGetDown() {
        Position position = new Position(5, 10);

        // Test getting the position downwards
        Position down = position.getDown();
        assertEquals(new Position(5, 11), down);
    }

    @Test
    void testGetRandomNeighbour() {
        Position position = new Position(5, 10);

        // Test getting a random neighbor. This would require some checks in case of random output.
        Position neighbour = position.getRandomNeighbour();
        // Ensure that the neighbour is one of the four possible positions
        assertTrue(
                neighbour.equals(position.getUp()) ||
                        neighbour.equals(position.getRight()) ||
                        neighbour.equals(position.getDown()) ||
                        neighbour.equals(position.getLeft())
        );
    }

    @Test
    void testEquals() {
        Position position1 = new Position(5, 10);
        Position position2 = new Position(5, 10);
        Position position3 = new Position(8, 10);

        // Test equality of positions
        assertTrue(position1.equals(position2)); // Same coordinates should be equal
        assertFalse(position1.equals(position3)); // Different coordinates should not be equal
    }

    @Test
    void testEqualsWithNull() {
        Position position = new Position(5, 10);

        // Test null comparison
        assertFalse(position.equals(null)); // Should return false when compared to null
    }

    @Test
    void testEqualsWithDifferentClass() {
        Position position = new Position(5, 10);
        String notAPosition = "Not a Position";

        // Test comparison with an object of a different class
        assertFalse(position.equals(notAPosition)); // Should return false when compared to a different class
    }
}
