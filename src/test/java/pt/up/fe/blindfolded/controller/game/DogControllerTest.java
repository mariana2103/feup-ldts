package pt.up.fe.blindfolded.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.controller.game.DogController;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.util.Arrays;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.controller.game.DogController;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.util.Arrays;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class DogControllerTest {

    private DogController dogController;
    private Room mockRoom;
    private Dog mockDog;
    private Winston mockWinston;

    @BeforeEach
    void setUp() {
        mockRoom = mock(Room.class);
        mockDog = mock(Dog.class);
        mockWinston = mock(Winston.class);

        when(mockRoom.getDogs()).thenReturn(Arrays.asList(mockDog));
        when(mockRoom.getWinston()).thenReturn(mockWinston);

        dogController = new DogController(mockRoom);
    }

    @Test
    void testMoveDog_RightMovement() {
        // Set up a dog moving right and check the next position
        Position currentPos = new Position(5, 5);
        when(mockDog.getPosition()).thenReturn(currentPos);  // Mock getPosition to return a valid position
        when(mockDog.isMovingRight()).thenReturn(true);

        Position nextPos = new Position(6, 5);
        when(mockRoom.isEmpty(nextPos)).thenReturn(true);  // Empty space

        dogController.moveDog(mockDog);

        // Verify that setPosition is invoked with the expected next position
        verify(mockDog).setPosition(nextPos);  // Ensure the position is updated
        verify(mockDog).setState(any());  // Ensure the dog's state was updated (walking right)
    }

    @Test
    void testMoveDog_BlockRightAndMoveLeft() {
        // Set up a dog moving right but hitting a boundary
        Position currentPos = new Position(5, 5);
        when(mockDog.getPosition()).thenReturn(currentPos);  // Mock getPosition to return a valid position
        when(mockDog.isMovingRight()).thenReturn(true);

        Position nextPos = new Position(6, 5);
        when(mockRoom.isEmpty(nextPos)).thenReturn(false);  // Blocked
        when(mockDog.getRightBound()).thenReturn(10);

        // Move left after hitting the obstacle
        Position newNextPos = new Position(4, 5);
        when(mockRoom.isEmpty(newNextPos)).thenReturn(true);

        dogController.moveDog(mockDog);

        // Verify the dog switched direction to left and moved
        verify(mockDog).setMovingRight(false);
        verify(mockDog).setDirection(DogDirection.LEFT);
        verify(mockDog).setState(any());
        verify(mockDog).setPosition(newNextPos);  // Ensure the dog moved left
    }

    @Test
    void testStep() throws Exception {
        // Simulate the time value
        long time = System.currentTimeMillis();
        dogController.step(null, null, time);  // Call step with mock time

        // Verify that moveDog is called for each dog
        verify(mockDog).setState(any());  // Ensure the dog's state is updated
    }

    @Test
    void testStoppedState() {
        // Test if the dogController behaves when stopped
        DogController.setStopped();
        assertTrue(DogController.isStopped(), "The controller should be stopped.");
    }

}
