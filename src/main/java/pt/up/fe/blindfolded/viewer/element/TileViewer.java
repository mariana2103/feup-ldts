package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Tile;

public class TileViewer implements ElementViewer<Tile> {
    @Override
    public void draw(Tile tile, LanternaGUI gui) {
        gui.drawTile(tile.getPosition());
    }
}