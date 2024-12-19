package pt.up.fe.blindfolded.viewer.element;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;


import java.util.List;

public class GameViewer extends Viewer<Room> {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final NPCViewer npcViewer;
    private final WinstonViewer winstonViewer;
    private final LockViewer lockViewer;
    private final KeyViewer keyViewer;


    //constructor
    public GameViewer(Room room, ViewerManager viewerManager) {
        super(room);
        this.tileViewer = viewerManager.getTileViewer();
        this.wallViewer = viewerManager.getWallViewer();
        this.npcViewer = viewerManager.getNpcViewer();
        this.winstonViewer = viewerManager.getWinstonViewer();
        this.lockViewer = viewerManager.getLockViewer();
        this.keyViewer = viewerManager.getKeyViewer();
    }

    @Override
    public void drawElements(LanternaGUI lanternaGUI){
        lanternaGUI.paintBackground("#eef5ed");
        drawElements(lanternaGUI, getModel().getTiles(), tileViewer);
        drawElements(lanternaGUI, getModel().getWalls(), wallViewer);
        drawElements(lanternaGUI, getModel().getNPCs(), npcViewer);
        drawElements(lanternaGUI, getModel().getKeys(), keyViewer);
        drawElements(lanternaGUI, getModel().getLocks(), lockViewer);
        drawElement(lanternaGUI, getModel().getWinston(), winstonViewer);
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

