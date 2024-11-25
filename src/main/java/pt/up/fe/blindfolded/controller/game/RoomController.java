package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.states.MenuState;


import java.io.IOException;

public class RoomController extends GameController {
    private final WinstonController winstonController;
    private final NPCObjectController npcObjectController;


    public RoomController(Room room) {
        super(room);

        this.winstonController = new WinstonController(room);
        this.npcObjectController = new NPCObjectController(room);
    }

    public void step(Game game, LanternaGUI.ACTION action, long time) throws IOException {
        if (action == LanternaGUI.ACTION.QUIT)
            game.setState(new MenuState(new Menu()));
        else {
            winstonController.step(game, action, time);
            npcObjectController.step(game, action, time);
        }
    }
}