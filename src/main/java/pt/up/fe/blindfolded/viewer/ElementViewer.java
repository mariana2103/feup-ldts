package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.screen.TerminalScreen;

public interface ElementViewer<T> {
    void draw(T model, TerminalScreen screen);
}