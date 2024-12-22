package pt.up.fe.blindfolded.viewer.text;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;

public interface TextViewer {
    void draw(char character, double x, double y, TextColor foregroundColor, GUI gui, int sizeMultiplier);
    void draw(String string, double x, double y, TextColor foregroundColor, GUI gui, int sizeMultiplier);
}
