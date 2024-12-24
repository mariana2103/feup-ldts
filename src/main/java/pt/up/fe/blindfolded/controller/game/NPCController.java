package pt.up.fe.blindfolded.controller.game;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.NPC;
import pt.up.fe.blindfolded.model.game.room.Room;

import java.util.Random;

import java.io.IOException;

public class NPCController extends GameController {
    private long lastMovement;
    private Random random;

    public NPCController(Room room) {
        super(room);
        this.lastMovement = 0;
        this.random = new Random();
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 250) {
            for (NPC npcObject : getModel().getNPCs())
                moveNPC(npcObject, npcObject.getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    void moveNPC(NPC npcObject, Position position) {
        if (getModel().isEmpty(position)) {
            npcObject.setPosition(position);
            if (getModel().getWinston().getPosition().equals(position))
                getModel().getWinston().decreaseVelocity();

        }
    }

    public long getLastMovement() {return lastMovement;
    }
}