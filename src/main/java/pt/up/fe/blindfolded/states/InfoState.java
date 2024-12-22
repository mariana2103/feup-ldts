package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.info.InfoController;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.lore.InfoViewer;

import java.awt.*;
import java.io.IOException;

public class InfoState extends State<Info> {
    public InfoState(Info model, SpriteLoader spriteLoader) throws IOException, FontFormatException {
        super(model, spriteLoader);
    }


    @Override
    protected StateViewer<Info> createStateViewer(ViewerManager viewerManager) {
        return new InfoViewer<>(getModel(),viewerManager);
    }

    @Override
    protected Controller<Info> getController() {
        return new InfoController(getModel());
    }
}