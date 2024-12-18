package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.questionaire.QuestionaireController;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.questionaire.QuestionaireViewer;

import java.io.IOException;

public class QuestionaireState extends State<Questionaire> {
    public QuestionaireState(Questionaire model, SpriteLoader spriteLoader) throws IOException {
        super(model, spriteLoader);
    }

    @Override
    protected Viewer<Questionaire> getViewer(ViewerManager viewerManager) throws IOException {
        return new QuestionaireViewer(getModel());
    }

    @Override
    protected Controller<Questionaire> getController() {
        return new QuestionaireController(getModel());
    }
}