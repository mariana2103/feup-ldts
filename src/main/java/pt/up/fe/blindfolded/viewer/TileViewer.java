package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.Tile;
import com.googlecode.lanterna.screen.TerminalScreen;

import com.googlecode.lanterna.TextCharacter;

public class TileViewer implements ElementViewer<Tile> {
    @Override
    public void draw(Tile tile, TerminalScreen screen) {
        // Set the character at the position (x, y) specified by the Tile object
        screen.setCharacter(tile.getX(), tile.getY(), TextCharacter.fromCharacter(tile.getCharacter())[0]);
    }
}
