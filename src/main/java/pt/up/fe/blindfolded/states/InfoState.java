package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.info.InfoController;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.lore.InfoViewer;

import java.io.IOException;

public class InfoState extends State<Info> {
    public InfoState(Info model) throws IOException {
        super(model);
    }

    @Override
    protected Viewer<Info> getViewer() {
        return new InfoViewer(getModel());
    }

    @Override
    protected Controller<Info> getController() {
        return new InfoController(getModel());
    }
}