package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.TileViewer;
import pt.up.fe.blindfolded.viewer.element.WallViewer;

import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;

    public ViewerManager(SpriteLoader spriteLoader) throws IOException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
    }

    public TileViewer getTileViewer() {
        return tileViewer;
    }

    public WallViewer getWallViewer() {
        return wallViewer;
    }

}
