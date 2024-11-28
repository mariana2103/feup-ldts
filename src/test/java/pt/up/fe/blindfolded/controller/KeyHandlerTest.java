package pt.up.fe.blindfolded.controller;

import pt.up.fe.blindfolded.controller.KeyHandler;
import pt.up.fe.blindfolded.model.Winston;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import com.googlecode.lanterna.input.KeyStroke;

@ExtendWith(MockitoExtension.class) // This ensures Mockito annotations are processed
class KeyHandlerTest {

    @Mock  // This tells Mockito to create a mock of Winston
    private Winston winston;

    @InjectMocks  // This tells Mockito to inject the mock into the KeyHandler instance
    private KeyHandler keyHandler;

    @BeforeEach
    void setUp() {
        // Mockito will automatically handle the mock initialization
    }

    @Test
    void testMoveUp() {
        KeyStroke key = new KeyStroke('w', false, false);
        keyHandler.processKey(key);
        Mockito.verify(winston).moveUp();  // Verify the moveUp method was called on the mock
    }

    @Test
    void testMoveDown() {
        KeyStroke key = new KeyStroke('s', false, false);
        keyHandler.processKey(key);
        Mockito.verify(winston).moveDown();  // Verify the moveDown method was called on the mock
    }

    @Test
    void testMoveLeft() {
        KeyStroke key = new KeyStroke('a', false, false);
        keyHandler.processKey(key);
        Mockito.verify(winston).moveLeft();  // Verify the moveLeft method was called on the mock
    }

    @Test
    void testMoveRight() {
        KeyStroke key = new KeyStroke('d', false, false);
        keyHandler.processKey(key);
        Mockito.verify(winston).moveRight();  // Verify the moveRight method was called on the mock
    }

    @Test
    void testNoMovementForOtherKeys() {
        KeyStroke key = new KeyStroke('x', false, false);
        keyHandler.processKey(key);
        Mockito.verifyNoInteractions(winston);  // Verifies no interaction with Winston for 'x'
    }

    // Additional tests to ensure 100% branch coverage

    @Test
    void testMoveUpWithShiftKey() {
        KeyStroke key = new KeyStroke('w', false, true);  // shift key is pressed
        keyHandler.processKey(key);
        Mockito.verify(winston).moveUp();  // Verify the moveUp method was called (handling shift key)
    }

    @Test
    void testMoveDownWithShiftKey() {
        KeyStroke key = new KeyStroke('s', false, true);  // shift key is pressed
        keyHandler.processKey(key);
        Mockito.verify(winston).moveDown();  // Verify the moveDown method was called (handling shift key)
    }

    @Test
    void testMoveLeftWithShiftKey() {
        KeyStroke key = new KeyStroke('a', false, true);  // shift key is pressed
        keyHandler.processKey(key);
        Mockito.verify(winston).moveLeft();  // Verify the moveLeft method was called (handling shift key)
    }

    @Test
    void testMoveRightWithShiftKey() {
        KeyStroke key = new KeyStroke('d', false, true);  // shift key is pressed
        keyHandler.processKey(key);
        Mockito.verify(winston).moveRight();  // Verify the moveRight method was called (handling shift key)
    }

    @Test
    void testNoMovementForEscapeKey() {
        KeyStroke key = new KeyStroke((char)27, false, false);  // Escape key using ASCII value
        keyHandler.processKey(key);
        Mockito.verifyNoInteractions(winston);  // Ensure no movement for escape key
    }
}
