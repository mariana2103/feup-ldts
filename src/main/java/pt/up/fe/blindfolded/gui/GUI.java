package pt.up.fe.blindfolded.gui;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.model.Position;

import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawText(Position position, String text, String color, String background);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    void paintBackground(String color);

    void drawPixel(double x, double y, TextColor color);

    int getWidth();
    int getHeight();

    void drawRectangle(double x, double y, int width, int height, TextColor frameColor);

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT,INTERACT}

}
