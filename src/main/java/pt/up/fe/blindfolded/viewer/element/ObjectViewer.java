package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Object;

public class ObjectViewer implements ElementViewer<Object> {
    @Override
    public void draw(Object object, LanternaGUI gui, long frameCount) {
        gui.drawNPC(object.getPosition());
    }
}