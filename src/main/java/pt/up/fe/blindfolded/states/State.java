package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private final Controller<T> controller;
    private final Viewer<T> viewer;

    public State(T model, SpriteLoader spriteLoader) throws IOException {
        this.model = model;
        this.viewer = getViewer(new ViewerManager(spriteLoader));
        this.controller = getController();
    }

    protected abstract Viewer<T> getViewer(ViewerManager viewerManager) throws IOException;

    protected abstract Controller<T> getController();

    public T getModel() {
        return model;
    }

    public void step(Game game, LanternaGUI gui, long time) throws IOException {
        LanternaGUI.ACTION action = gui.getNextAction();
        controller.step(game, action, time);
        viewer.draw(gui);
    }
}