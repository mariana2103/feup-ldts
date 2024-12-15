package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.InfoObject;

public class InfoObjectsViewer implements ElementViewer<InfoObject> {
    @Override
    public void draw(InfoObject infoObject, LanternaGUI gui) {
        gui.drawInfoObject(infoObject.getPosition());
    }
}