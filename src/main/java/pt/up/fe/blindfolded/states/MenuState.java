package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.menu.MenuController;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.menu.MenuViewer;

import java.io.IOException;

public class MenuState extends State<Menu> {
    public MenuState(Menu model) throws IOException {
        super(model);
    }

    @Override
    protected Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}