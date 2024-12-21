package pt.up.fe.blindfolded.viewer.element;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.Viewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;


import java.io.IOException;
import java.util.List;

public class GameViewer extends Viewer<Room> {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;
    private final GhostViewer ghostViewer;
    private long frameCount = 0;
    private final NPCViewer npcViewer;
    private final LockViewer lockViewer;
    private final KeyViewer keyViewer;


    //constructor
    public GameViewer(Room room, ViewerManager viewerManager) {
        super(room);
        this.tileViewer = viewerManager.getTileViewer();
        this.wallViewer = viewerManager.getWallViewer();
        this.winstonViewer = viewerManager.getWinstonViewer();
        this.dogViewer = viewerManager.getDogViewer();
        this.ghostViewer = viewerManager.getGhostViewer();
        this.npcViewer = viewerManager.getNpcViewer();
        this.lockViewer = viewerManager.getLockViewer();
        this.keyViewer = viewerManager.getKeyViewer();
    }

    private <T extends Element> void iterateAndDraw(LanternaGUI lanternaGUI, List<T> elements, ElementViewer<T> viewer) {

        if (elements == null || viewer == null || lanternaGUI == null) {
            return;
        }
        for (T element : elements) {
            drawElement(lanternaGUI, element, viewer);
        }
    }

    @Override
    public void drawElements(LanternaGUI lanternaGUI) throws IOException {
        iterateAndDraw(lanternaGUI, getModel().getTiles(), tileViewer);
        iterateAndDraw(lanternaGUI, getModel().getWalls(), wallViewer);
        iterateAndDraw(lanternaGUI, getModel().getDog(), dogViewer);
        iterateAndDraw(lanternaGUI, getModel().getGhost(), ghostViewer);
        iterateAndDraw(lanternaGUI, getModel().getTiles(), tileViewer);
        iterateAndDraw(lanternaGUI, getModel().getWalls(), wallViewer);
        iterateAndDraw(lanternaGUI, getModel().getNPCs(), npcViewer);
        iterateAndDraw(lanternaGUI, getModel().getKeys(), keyViewer);
        iterateAndDraw(lanternaGUI, getModel().getLocks(), lockViewer);
        drawElement(lanternaGUI, getModel().getWinston(), winstonViewer);


        //Drawing interaction text (kinda random)
        lanternaGUI.drawText(new Position(0, 0),
                getModel().getWinston().isInteractable() ? "Press 'E' to interact" : "", "#FFD700","#eef5ed");

        Winston winston = getModel().getWinston();
        if (winston != null) {
            drawElement(lanternaGUI, winston, winstonViewer);
        }
        frameCount++;
    }

    private <T extends Element> void drawElement(LanternaGUI lanternaGUI, T element, ElementViewer<T> viewer) {
        viewer.draw(element, lanternaGUI,frameCount);
    }
}

