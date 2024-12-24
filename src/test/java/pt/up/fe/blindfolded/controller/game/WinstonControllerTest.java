package pt.up.fe.blindfolded.controller.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class WinstonControllerTest {

    private Room room;
    private Game game;
    private WinstonController winstonController;
    private Winston winston;
    private GUI.ACTION action;

    @BeforeEach
    public void setUp() {
        room = mock(Room.class);
        game = mock(Game.class);
        winston = mock(Winston.class);
        when(room.getWinston()).thenReturn(winston);
        winstonController = new WinstonController(room);
    }



    @Test
    public void testUpdateDogProximity() {
        // Simulate Winston's position
        Position position = new Position(5, 5);
        when(winston.getPosition()).thenReturn(position);

        // Mock the Dog class
        Dog mockDog = mock(Dog.class);

        // Simulate that there is a dog nearby
        when(room.isDog(any(Position.class))).thenReturn(mockDog);

        // Call the method directly since we only want to check the dog proximity logic
        winstonController.updateDogProximity();

        // Verify that Winston is marked as near the dog
        assertTrue(winstonController.isNearDog);
    }


}
