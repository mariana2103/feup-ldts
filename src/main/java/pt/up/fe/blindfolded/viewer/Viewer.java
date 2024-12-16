package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.gui.LanternaGUI;

import java.io.IOException;

public abstract class Viewer<T> {
    private final T model;

    public Viewer(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public void draw(LanternaGUI lanternaGUI) throws IOException {
        lanternaGUI.clear();
        drawElements(lanternaGUI);
        lanternaGUI.refresh();
    }

    protected abstract void drawElements(LanternaGUI lanternaGUI) throws IOException;
}