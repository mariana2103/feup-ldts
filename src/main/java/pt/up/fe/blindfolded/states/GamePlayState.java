package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.game.RoomController;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.element.GameViewer;

import java.io.IOException;

public class GamePlayState extends State<Room> {
    public GamePlayState(Room room,  SpriteLoader spriteLoader) throws IOException {
        super(room,spriteLoader);
    }

    @Override
    protected Viewer<Room> getViewer(ViewerManager viewerManager) {
        return new GameViewer(getModel(), viewerManager);
    }

    @Override
    protected Controller<Room> getController() {
        return new RoomController(getModel());
    }
}
