package pt.up.fe.blindfolded.gui;

import pt.up.fe.blindfolded.model.Position;

import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawWinston(Position position);

    void drawRoom(Position position);

    void drawObject(Position position);

    void drawText(Position position, String text, String color, String background);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    void paintBackground(String color);

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT,INTERACT}

}
