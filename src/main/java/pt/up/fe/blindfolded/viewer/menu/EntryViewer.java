package pt.up.fe.blindfolded.viewer.menu;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.text.TextViewer;


public class EntryViewer {
    private final TextViewer textViewer;


    public EntryViewer(TextViewer textViewer) {
        this.textViewer = textViewer;
    }

    public void draw(Position position,String entryText, TextColor color, GUI gui, int sizeMultiplier) {
        textViewer.draw(entryText, position.getX(), position.getY(), color, gui,sizeMultiplier);
    }

}
