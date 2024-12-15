package pt.up.fe.blindfolded.viewer.element;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.Viewer;


import java.util.List;

public class GameViewer extends Viewer<Room> {
    public GameViewer(Room room) {
        super(room);
    }

    @Override
    public void drawElements(LanternaGUI lanternaGUI) {
        lanternaGUI.paintBackground("#eef5ed");
        drawElements(lanternaGUI, getModel().getTiles(), new TileViewer());
        drawElements(lanternaGUI, getModel().getNPCs(), new NPCViewer());
        drawElements(lanternaGUI, getModel().getKeys(), new KeyViewer());
        drawElements(lanternaGUI, getModel().getLocks(), new LockViewer());
        drawElements(lanternaGUI, getModel().getInfoObjects(), new InfoObjectsViewer());
        drawElement(lanternaGUI, getModel().getWinston(), new WinstonViewer());
        lanternaGUI.drawText(new Position(0, 0), getModel().getWinston().isInteractable() ? "Press 'E' to interact" : "", "#FFD700","#eef5ed");
    }

    private <T extends Element> void drawElements(LanternaGUI lanternaGUI, List<T> elements, ElementViewer<T> viewer) {
        if (elements == null || viewer == null || lanternaGUI == null) {
            return;
        }

        for (T element : elements) {
            drawElement(lanternaGUI, element, viewer);
        }
    }


    private <T extends Element> void drawElement(LanternaGUI lanternaGUI, T element, ElementViewer<T> viewer) {
        viewer.draw(element, lanternaGUI);
    }
}

