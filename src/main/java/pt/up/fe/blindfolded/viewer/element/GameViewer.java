package pt.up.fe.blindfolded.viewer.element;


import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.Element;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.room.Room;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;


import java.io.IOException;
import java.util.List;


public class GameViewer<T extends Room> extends StateViewer<T> {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;
    private final GhostViewer ghostViewer;
    private long frameCount = 0;
    private final LockViewer lockViewer;
    private final KeyViewer keyViewer;

    private final EntryViewer entryViewer;


    //constructor
    public GameViewer(T room, ViewerManager viewerManager) {
        super(room);
        this.tileViewer = viewerManager.getTileViewer();
        this.wallViewer = viewerManager.getWallViewer();
        this.winstonViewer = viewerManager.getWinstonViewer();
        this.dogViewer = viewerManager.getDogViewer();
        this.ghostViewer = viewerManager.getGhostViewer();
        this.lockViewer = viewerManager.getLockViewer();
        this.keyViewer = viewerManager.getKeyViewer();
        this.entryViewer = viewerManager.getEntryViewer();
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
    public void draw(GUI lanternaGUI) throws IOException {
        lanternaGUI.clear();
        drawElements((LanternaGUI) lanternaGUI);
        lanternaGUI.refresh();
    }


    public void drawElements(LanternaGUI lanternaGUI) {
        iterateAndDraw(lanternaGUI, getModel().getTiles(), tileViewer);
        iterateAndDraw(lanternaGUI, getModel().getWalls(), wallViewer);
        iterateAndDraw(lanternaGUI, getModel().getDogs(), dogViewer);
        iterateAndDraw(lanternaGUI, getModel().getGhosts(), ghostViewer);
        iterateAndDraw(lanternaGUI, getModel().getKeys(), keyViewer);
        iterateAndDraw(lanternaGUI, getModel().getLocks(), lockViewer);
        drawElement(lanternaGUI, getModel().getWinston(), winstonViewer);
        if (getModel().getWinston().isInteracted() != null){
            if (getModel().getWinston().isInteracted().isPrinted()){
                entryViewer.draw(new Position(20,270),
                        getModel() .getWinston().getInfoUnlocked(),
                        StateViewer.GameTextColor,
                        lanternaGUI,
                        1);
            }
            else {entryViewer.draw(new Position(20,270),
                    getModel() .getWinston().getInfo(),
                    StateViewer.GameTextColor,
                    lanternaGUI,
                    1);}

        }
        else if (getModel().getWinston().isInteractable()){
            entryViewer.draw(new Position(20, 280),
                    "Press 'E' to interact",
                    StateViewer.GameTextColor,
                    lanternaGUI,
                    1);
        }
        if (getModel().getWinston().hasInformation() != null){
            String[] lines = getModel().getWinston().hasInformation().split("/");
            for (int i = 0; i < lines.length; i++) {
                entryViewer.draw(
                        new Position(20, 260 + (i*10)),
                        lines[i],
                        StateViewer.notSelectedColor,
                        lanternaGUI,
                        1);

            }
        }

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

