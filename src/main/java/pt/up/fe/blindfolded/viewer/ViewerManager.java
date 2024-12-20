package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.*;

import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;
    private final GhostViewer ghostViewer;

    public ViewerManager(SpriteLoader spriteLoader) throws IOException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
        this.winstonViewer = new WinstonViewer(spriteLoader);
        this.dogViewer = new DogViewer(spriteLoader);
        this.ghostViewer = new GhostViewer(spriteLoader);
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

    public GhostViewer getGhostViewer() {return ghostViewer;}
}
