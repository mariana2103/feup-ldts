package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;

public class WinstonViewer implements ElementViewer<Winston> {

    @Override
    public void draw(Winston winston, LanternaGUI gui) {
        gui.drawWinston(winston.getPosition());
    }
}