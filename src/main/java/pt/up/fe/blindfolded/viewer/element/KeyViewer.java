package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Key;

public class KeyViewer implements ElementViewer<Key> {
    @Override
    public void draw(Key key, LanternaGUI gui, long FrameCount) {
        gui.drawKey(key.getPosition());
    }
}
