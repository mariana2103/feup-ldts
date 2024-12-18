package pt.up.fe.blindfolded.controller.info;


import pt.up.fe.blindfolded.Game;
import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.room.RoomLoader;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.states.GamePlayState;
import pt.up.fe.blindfolded.states.QuestionaireState;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

public class InfoController extends Controller<Info> {

    public InfoController(Info info) {
        super(info);
    }

    @Override
    public void step(Game game, LanternaGUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.SELECT) {
            game.setState(new GamePlayState(new RoomLoader("avg_garden").createRoom(),game.getSpriteLoader()));
        } else if (action == GUI.ACTION.INTERACT) {
            game.setState(new QuestionaireState(new Questionaire(),game.getSpriteLoader()));
        }
    }
}
