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
    void testStoppedState() {
        // Test if the dogController behaves when stopped
        DogController.setStopped();
        assertTrue(DogController.isStopped(), "The controller should be stopped.");
    }

}
