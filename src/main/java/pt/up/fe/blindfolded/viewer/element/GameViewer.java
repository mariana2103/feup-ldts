package pt.up.fe.blindfolded.viewer.element;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.Tile;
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
    private long frameCount = 0;

    //constructor
    public GameViewer(Room room, ViewerManager viewerManager) {
        super(room);
        this.tileViewer = viewerManager.getTileViewer();
        this.wallViewer = viewerManager.getWallViewer();
        this.winstonViewer = viewerManager.getWinstonViewer();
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
        iterateAndDraw(lanternaGUI, getModel().getNPCs(), new NPCViewer());
        iterateAndDraw(lanternaGUI, getModel().getKeys(), new KeyViewer());
        iterateAndDraw(lanternaGUI, getModel().getLocks(), new LockViewer());


        //Drawing interaction text (kinda random)
        lanternaGUI.drawText(new Position(0, 0),
                getModel().getWinston().isInteractable() ? "Press 'E' to interact" : "", "#FFD700","#eef5ed");

        Winston winston = getModel().getWinston();
        if (winston != null) {
            Position winstonPosition = winston.getPosition();
            Tile tileUnderWinston = getModel().getTileAt(winstonPosition);
            if (tileUnderWinston != null) {
                drawElement(lanternaGUI, tileUnderWinston, tileViewer);
            }
            drawElement(lanternaGUI, winston, winstonViewer);

        }

        frameCount++;
    }

    private <T extends Element> void drawElement(LanternaGUI lanternaGUI, T element, ElementViewer<T> viewer) {
        viewer.draw(element, lanternaGUI, frameCount);
    }
}

