package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    private Position position;

    @BeforeEach
    void setUp() {
        // Initialize Position object with x = 10 and y = 20
        position = new Position(10, 20);
    }

    @Test
    void testConstructor() {
        // Ensure the constructor initializes x and y correctly
        assertNotNull(position);
        assertEquals(10, position.getX());
        assertEquals(20, position.getY());
    }

    @Test
    void testGetX() {
        // Ensure getX returns the correct value
        assertEquals(10, position.getX());
    }

    @Test
    void testGetY() {
        // Ensure getY returns the correct value
        assertEquals(20, position.getY());
    }

    @Test
    void testSetX() {
        // Ensure setX updates the x value correctly
        position.setX(30);
        assertEquals(30, position.getX());
    }

    @Test
    void testSetY() {
        // Ensure setY updates the y value correctly
        position.setY(40);
        assertEquals(40, position.getY());
    }

    @Test
    void testSetXAndY() {
        // Ensure both x and y can be updated correctly
        position.setX(50);
        position.setY(60);
        assertEquals(50, position.getX());
        assertEquals(60, position.getY());
    }
}
