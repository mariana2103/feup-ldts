
import Model.Element;
import Model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElementTest {

    private TestElement element;

    @BeforeEach
    void setUp() {
        element = new TestElement(10, 20);
    }

    @Test
    void testConstructor() {
        // Ensure the constructor initializes the position correctly
        assertNotNull(element.getPosition());
        assertEquals(10, element.getX());
        assertEquals(20, element.getY());
    }

    @Test
    void testGetPosition() {
        // Ensure getPosition returns the correct position
        Position position = element.getPosition();
        assertNotNull(position);
        assertEquals(10, position.getX());
        assertEquals(20, position.getY());
    }

    @Test
    void testGetX() {
        // Ensure getX returns the correct x position
        assertEquals(10, element.getX());
    }

    @Test
    void testGetY() {
        // Ensure getY returns the correct y position
        assertEquals(20, element.getY());
    }

    @Test
    void testSetX() {
        // Ensure setX updates the x position
        element.setX(30);
        assertEquals(30, element.getX());
    }

    @Test
    void testSetY() {
        // Ensure setY updates the y position
        element.setY(40);
        assertEquals(40, element.getY());
    }

    // A concrete subclass for testing, as Element is abstract
    private static class TestElement extends Element {
        public TestElement(int x, int y) {
            super(x, y);
        }
    }
}
