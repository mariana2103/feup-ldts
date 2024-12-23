package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.InfoObject;

public class InfoObjectViewer implements ElementViewer<InfoObject> {
    @Override
    public void draw(InfoObject infoObject, LanternaGUI gui,long frameCount) {
        gui.drawInfoObject(infoObject.getPosition());
    }

}