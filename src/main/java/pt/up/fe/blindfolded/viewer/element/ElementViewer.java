package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;

public interface ElementViewer<T extends Element> {
    void draw(T element, LanternaGUI gui);
}