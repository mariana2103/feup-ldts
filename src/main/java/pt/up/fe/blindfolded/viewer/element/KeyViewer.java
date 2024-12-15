package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Key;

public class KeyViewer implements ElementViewer<Key> {
    @Override
    public void draw(Key key, LanternaGUI gui) {
        gui.drawKey(key.getPosition());
    }
}
