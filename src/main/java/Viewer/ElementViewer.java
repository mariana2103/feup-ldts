package Viewer;

import com.googlecode.lanterna.screen.TerminalScreen;

public interface ElementViewer<T> {
    void draw(T model, TerminalScreen screen);
}