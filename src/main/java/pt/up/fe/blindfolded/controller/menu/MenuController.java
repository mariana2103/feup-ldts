package pt.up.fe.blindfolded.controller.menu;


import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.states.InfoState;

import java.awt.*;
import java.io.IOException;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, LanternaGUI.ACTION action, long time) throws IOException, FontFormatException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedExit()) game.setState(null);
                else if (getModel().isSelectedStart()){
                    Questionaire.resetCurrentquestion();
                    Questionaire.resetlives();
                    game.setState(new InfoState(new Info(),game.getSpriteLoader()));
                }
                else if (getModel().isSelectedControl()){
                    game.setState(new InfoState(new Info(),game.getSpriteLoader()));
                }
        }
    }
}
