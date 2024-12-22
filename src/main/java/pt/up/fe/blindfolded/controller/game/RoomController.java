package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.states.MenuState;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.element.WinstonViewer;


import java.awt.*;
import java.io.IOException;
import java.util.Arrays;

public class RoomController extends GameController {
    private final WinstonController winstonController;
    private final DogController dogController;
    private final GhostController ghostController;
    //private final NPCController npcObjectController;


    public RoomController(Room room) {
        super(room);

        this.winstonController = new WinstonController(room);
        this.dogController = new DogController(room);
        this.ghostController = new GhostController(room);
        //this.npcObjectController = new NPCController(room);
    }

    public void step(Game game, LanternaGUI.ACTION action, long time) throws IOException, FontFormatException {
        if (action == LanternaGUI.ACTION.QUIT)
            game.setState(new MenuState(new Menu("Menu", Arrays.asList("Restart", "Exit")),game.getSpriteLoader()));
        else {
            winstonController.step(game, action, time);
            dogController.step(game, action, time);
            ghostController.step(game, action, time);
            //npcObjectController.step(game, action, time);
        }
    }
}