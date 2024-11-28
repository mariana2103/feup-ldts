package pt.up.fe.blindfolded.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WinstonTest {

    Winston winston = new Winston(10, 10);

    @Test
    void testMoveUp() {
        // Arrange
        int initialY = winston.getY();

        // Act
        winston.moveUp();

        // Assert
        assertEquals(initialY - 1, winston.getY(), "Winston should move up (decrease y position)");
    }

    @Test
    void testMoveDown() {
        // Arrange
        int initialY = winston.getY();

        // Act
        winston.moveDown();

        // Assert
        assertEquals(initialY + 1, winston.getY(), "Winston should move down (increase y position)");
    }

    @Test
    void testMoveLeft() {
        // Arrange
        int initialX = winston.getX();

        // Act
        winston.moveLeft();

        // Assert
        assertEquals(initialX - 1, winston.getX(), "Winston should move left (decrease x position)");
    }

    @Test
    void testMoveRight() {
        // Arrange
        int initialX = winston.getX();

        // Act
        winston.moveRight();

        // Assert
        assertEquals(initialX + 1, winston.getX(), "Winston should move right (increase x position)");
    }

}
