package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.DogViewer;
import pt.up.fe.blindfolded.viewer.element.TileViewer;
import pt.up.fe.blindfolded.viewer.element.WallViewer;
import pt.up.fe.blindfolded.viewer.element.WinstonViewer;

import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;

    public ViewerManager(SpriteLoader spriteLoader) throws IOException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
        this.winstonViewer = new WinstonViewer(spriteLoader);
        this.dogViewer = new DogViewer(spriteLoader);
    }

    public TileViewer getTileViewer() {
        return tileViewer;
    }

    public WallViewer getWallViewer() {
        return wallViewer;
    }

    public WinstonViewer getWinstonViewer() {
        return winstonViewer;
    }

    public DogViewer getDogViewer() {return dogViewer;}
}
