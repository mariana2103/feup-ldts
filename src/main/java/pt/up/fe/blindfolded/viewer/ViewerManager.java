package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.TileViewer;

import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;

    public ViewerManager(SpriteLoader spriteLoader) throws IOException {
        this.tileViewer = new TileViewer(spriteLoader);
    }

    public TileViewer getTileViewer() {
        return tileViewer;
    }
}
