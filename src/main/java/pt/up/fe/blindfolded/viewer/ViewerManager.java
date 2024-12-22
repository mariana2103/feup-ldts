package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.*;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.menu.LifeViewer;
import pt.up.fe.blindfolded.viewer.menu.LogoViewer;
import pt.up.fe.blindfolded.viewer.text.GameTextViewer;
import pt.up.fe.blindfolded.viewer.text.TextViewer;

import java.awt.*;
import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final WinstonViewer winstonViewer;
    private final DogViewer dogViewer;
    private final GhostViewer ghostViewer;
    private final NPCViewer npcViewer;
    private final KeyViewer KeyViewer;
    private final LockViewer LockViewer;
    private final EntryViewer EntryViewer;
    private final TextViewer TextViewer;
    private final LogoViewer LogoViewer;
    private final LifeViewer LifeViewer;


    public ViewerManager(SpriteLoader spriteLoader) throws IOException, FontFormatException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
        this.winstonViewer = new WinstonViewer(spriteLoader);
        this.dogViewer = new DogViewer(spriteLoader);
        this.ghostViewer = new GhostViewer(spriteLoader);
        this.npcViewer = new NPCViewer();
        this.KeyViewer = new KeyViewer();
        this.LockViewer = new LockViewer();
        this.TextViewer = new GameTextViewer();
        this.EntryViewer = new EntryViewer(this.TextViewer);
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
    public NPCViewer getNpcViewer() { return npcViewer;
    }

    public LockViewer getLockViewer() { return LockViewer;
    }

    public KeyViewer getKeyViewer() { return  KeyViewer;
    }

    public EntryViewer getEntryViewer() {
        return EntryViewer;
    }
    public LogoViewer getLogoViewer() {
        return LogoViewer;
    }
    public TextViewer getTextViewer() {
        return TextViewer;
    }

    public LifeViewer getLifeViewer() {
        return LifeViewer;
    }
}
