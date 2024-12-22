package pt.up.fe.blindfolded.viewer.menu;



import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.IOException;

public class MenuViewer<T extends Menu> extends StateViewer<T> {
    private final EntryViewer entryViewer;
    private final LogoViewer logoViewer;

    public MenuViewer(T menu, ViewerManager viewerManager) {
        super(menu);
        this.entryViewer = viewerManager.getEntryViewer();
        this.logoViewer = viewerManager.getLogoViewer();
    }

    @Override
    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawBackgroundAndFrame(gui, StateViewer.frameColor, StateViewer.backgroundColor);
        for (int i = 0; i < getModel().getNumberEntries(); i++)
            entryViewer.draw(
                    new Position(85, 160 + (i*30)),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? StateViewer.selectedColor : StateViewer.notSelectedColor,
                    gui,
                    3);
        logoViewer.draw(gui, 5, 5);
        gui.refresh();
    }
}

