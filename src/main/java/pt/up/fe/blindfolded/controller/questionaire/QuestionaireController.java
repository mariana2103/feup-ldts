package pt.up.fe.blindfolded.controller.questionaire;


import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.states.MenuState;
import pt.up.fe.blindfolded.states.QuestionaireState;

import java.io.IOException;
import java.util.Arrays;

public class QuestionaireController extends Controller<Questionaire> {
    public QuestionaireController(Questionaire questionaire) {
        super(questionaire);
    }

    @Override
    public void step(Game game, LanternaGUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousAnswer();
                break;
            case DOWN:
                getModel().nextAnswer();
                break;
            case SELECT:
                if (getModel().isCorrect()) game.setState(new QuestionaireState(new Questionaire(),game.getSpriteLoader()));
                else{
                    Questionaire.decreaselives();
                    if (Questionaire.nolives()) game.setState(new MenuState(new Menu("YOU LOST", Arrays.asList("Restart", "Exit")),game.getSpriteLoader()));
                    else game.setState(new QuestionaireState(new Questionaire(),game.getSpriteLoader()));
                }
        }
    }
}
