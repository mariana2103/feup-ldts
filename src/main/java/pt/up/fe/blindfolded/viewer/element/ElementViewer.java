package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Element;

public interface ElementViewer<T extends Element> {
    void draw(T element, LanternaGUI gui);
}