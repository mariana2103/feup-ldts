package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.io.IOException;

public class NPCObjectController extends GameController {
    private long lastMovement;

    public NPCObjectController(Room room) {
        super(room);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (NPC npcObject : getModel().getNPCs())
                moveNPC(npcObject , npcObject .getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    private void moveNPC(NPC npcObject, Position position) {
        if (getModel().isEmpty(position)) {
            npcObject.setPosition(position);
            if (getModel().getWinston().getPosition().equals(position))
                getModel().getWinston().decreasevelocity();

        }
    }
}