package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.menu.MenuController;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.MenuViewer;


import java.awt.*;
import java.io.IOException;

public class MenuState extends State<Menu> {
    public MenuState(Menu model, SpriteLoader spriteLoader) throws IOException, FontFormatException {
        super(model, spriteLoader);
    }

    @Override
    protected StateViewer<Menu> createStateViewer(ViewerManager viewerManager) {
        return new MenuViewer<>(getModel(), viewerManager);
    }
    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }

}