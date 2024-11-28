package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WinstonTest {

    @BeforeEach
    void setUp() {
        // Reset the Winston instance before each test
        Winston.setInstance(null); // Reset the Singleton instance
    }

    @Test
    void testSingletonInstance() {
        // Arrange
        Winston instance1 = Winston.getInstance();
        Winston instance2 = Winston.getInstance();

        // Assert
        assertSame(instance1, instance2, "Winston should return the same instance every time");
    }

    @Test
    void testMoveUp() {
        // Arrange
        Winston winston = Winston.getInstance();
        int initialY = winston.getY();

        // Act
        winston.moveUp();

        // Assert
        assertEquals(initialY - 1, winston.getY(), "Winston should move up (decrease y position)");
    }

    @Test
    void testMoveDown() {
        // Arrange
        Winston winston = Winston.getInstance();
        int initialY = winston.getY();

        // Act
        winston.moveDown();

        // Assert
        assertEquals(initialY + 1, winston.getY(), "Winston should move down (increase y position)");
    }

    @Test
    void testMoveLeft() {
        // Arrange
        Winston winston = Winston.getInstance();
        int initialX = winston.getX();

        // Act
        winston.moveLeft();

        // Assert
        assertEquals(initialX - 1, winston.getX(), "Winston should move left (decrease x position)");
    }

    @Test
    void testMoveRight() {
        // Arrange
        Winston winston = Winston.getInstance();
        int initialX = winston.getX();

        // Act
        winston.moveRight();

        // Assert
        assertEquals(initialX + 1, winston.getX(), "Winston should move right (increase x position)");
    }

}
