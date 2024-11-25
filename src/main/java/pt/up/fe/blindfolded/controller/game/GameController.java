package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.model.game.room.Room;

public abstract class GameController extends Controller<Room> {
    public GameController(Room room) {
        super(room);
    }
}