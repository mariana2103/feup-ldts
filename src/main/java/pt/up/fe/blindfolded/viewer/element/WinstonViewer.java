package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class WinstonViewer implements ElementViewer<Winston> {
    private final Map<Class<?>, Map<WinstonDirection, Sprite[]>> spriteMap;

    public WinstonViewer(SpriteLoader spriteLoader) throws IOException {
        spriteMap = new HashMap<>();

        //Map for IDLE SPRITES
        Map<WinstonDirection, Sprite[]> idleSprites = new HashMap<>();
        idleSprites.put(WinstonDirection.LEFT, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_stand_sideL.png")
        });
        idleSprites.put(WinstonDirection.RIGHT, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_stand_sideR.png")
        });
        idleSprites.put(WinstonDirection.UP, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_stand_back.png")
        });
        idleSprites.put(WinstonDirection.DOWN, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_stare.png")
        });
        spriteMap.put(IdleState.class, idleSprites);

        //Map for WALKING SPRITES
        Map<WinstonDirection, Sprite[]> walkingSprites = new HashMap<>();
        walkingSprites.put(WinstonDirection.LEFT, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_walk_sideL.png"),
                spriteLoader.getSprite("sprites/winston/winston_walk_sideL-2.png"),
        });
        walkingSprites.put(WinstonDirection.RIGHT, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_walk_sideR.png"),
                spriteLoader.getSprite("sprites/winston/winston_walk_sideR-2.png")
        });
        walkingSprites.put(WinstonDirection.UP, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_walk_backL.png"),
                spriteLoader.getSprite("sprites/winston/winston_walk_backR.png")
        });
        walkingSprites.put(WinstonDirection.DOWN, new Sprite[] {
                spriteLoader.getSprite("sprites/winston/winston_frontL.png"),
                spriteLoader.getSprite("sprites/winston/winston_frontR.png")
        });
        spriteMap.put(WalkingState.class, walkingSprites);
    }

    @Override
    public void draw(Winston element, LanternaGUI gui) {

    }
}