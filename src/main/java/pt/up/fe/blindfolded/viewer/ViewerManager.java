package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.*;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.menu.LifeViewer;
import pt.up.fe.blindfolded.viewer.menu.LogoViewer;
import pt.up.fe.blindfolded.viewer.text.GameTextViewer;

import java.awt.*;
import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;
    private final GhostViewer ghostViewer;
    private final EntryViewer EntryViewer;
    private final LogoViewer LogoViewer;
    private final LifeViewer LifeViewer;


    public ViewerManager(SpriteLoader spriteLoader) throws IOException, FontFormatException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
        this.winstonViewer = new WinstonViewer(spriteLoader);
        this.dogViewer = new DogViewer(spriteLoader);
        this.ghostViewer = new GhostViewer(spriteLoader);
        pt.up.fe.blindfolded.viewer.text.TextViewer textViewer = new GameTextViewer();
        this.EntryViewer = new EntryViewer(textViewer);
        this.LogoViewer = new LogoViewer(spriteLoader);
        this.LifeViewer = new LifeViewer(spriteLoader);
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

    public EntryViewer getEntryViewer() {
        return EntryViewer;
    }
    public LogoViewer getLogoViewer() {
        return LogoViewer;
    }
    public LifeViewer getLifeViewer() {
        return LifeViewer;
    }
}
