package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.viewer.element.NPCViewer;
import pt.up.fe.blindfolded.viewer.element.TileViewer;
import pt.up.fe.blindfolded.viewer.element.WallViewer;
import pt.up.fe.blindfolded.viewer.element.WinstonViewer;
import pt.up.fe.blindfolded.viewer.element.KeyViewer;
import pt.up.fe.blindfolded.viewer.element.LockViewer;

import java.io.IOException;

public class ViewerManager {
    private final TileViewer tileViewer;
    private final WallViewer wallViewer;
    private final NPCViewer npcViewer;
    private final WinstonViewer winstonViewer;
    private final KeyViewer KeyViewer;
    private final LockViewer LockViewer;


    public ViewerManager(SpriteLoader spriteLoader) throws IOException {
        this.tileViewer = new TileViewer(spriteLoader);
        this.wallViewer = new WallViewer(spriteLoader);
        this.npcViewer = new NPCViewer();
        this.winstonViewer = new WinstonViewer();
        this.KeyViewer = new KeyViewer();
        this.LockViewer = new LockViewer();
    }

    public TileViewer getTileViewer() {
        return tileViewer;
    }

    public WallViewer getWallViewer() {
        return wallViewer;
    }

    public NPCViewer getNpcViewer() { return npcViewer;
    }

    public WinstonViewer getWinstonViewer() { return winstonViewer;
    }

    public LockViewer getLockViewer() { return LockViewer;
    }

    public KeyViewer getKeyViewer() { return  KeyViewer;
    }
}
