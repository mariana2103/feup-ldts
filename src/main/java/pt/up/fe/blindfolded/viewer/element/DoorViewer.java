package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.room.Door;

public class DoorViewer implements ElementViewer<Door> {
    @Override
    public void draw(Door door, LanternaGUI gui,long frameCount) {
        gui.drawDoor(door.getPosition());
    }
}