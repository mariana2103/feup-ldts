package pt.up.fe.blindfolded.viewer.menu;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.Viewer;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu menu) {
        super(menu);
    }

    @Override
    public void drawElements(LanternaGUI lanternaGUI) {
        lanternaGUI.paintBackground("#eef5ed");
        lanternaGUI.drawText(new Position(5, 5), getModel().getText(), "#6a9176","#eef5ed");

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            lanternaGUI.drawText(
                    new Position(5, 7 + i),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? "#6a9176" : "#94b39d","#eef5ed");
    }
}
