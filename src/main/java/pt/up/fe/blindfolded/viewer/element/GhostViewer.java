package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.ghost.AliveState;
import pt.up.fe.blindfolded.model.game.elements.ghost.Ghost;
import pt.up.fe.blindfolded.model.game.elements.ghost.GhostState;
import pt.up.fe.blindfolded.model.game.elements.ghost.VanishingState;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GhostViewer implements ElementViewer<Ghost> {
    private final Map<Class<?>, Sprite[]> spriteMap;

    public GhostViewer(SpriteLoader spriteLoader) throws IOException, IOException {
    spriteMap = new HashMap<>();

    // Alive state sprites (same for idle and moving)
    Sprite[] aliveSprites = new Sprite[] {
            spriteLoader.getSprite("sprites/ghost/bghost_normal_1_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_2_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_3_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_4_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_3_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_4_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_2_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_normal_1_16x16.png"),
    };
        spriteMap.put(AliveState.class, aliveSprites);

    // Vanishing state sprites (death animation)
    Sprite[] vanishingSprites = new Sprite[] {
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_1_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_2_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_3_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_4_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_5_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_6_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_7_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_8_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_9_16x16.png"),
            spriteLoader.getSprite("sprites/ghost/bghost_vanish_10_16x16.png")
    };
        spriteMap.put(VanishingState.class, vanishingSprites);
}

    private Sprite getSprite(Ghost ghost, long frameCount) {
        Class<?> stateClass = ghost.getState().getClass();

        Sprite[] spriteSequence = spriteMap.get(stateClass);

        if (spriteSequence == null) {
            return null;
        }

        // For vanishing animation,stop at the last frame
        if (stateClass == VanishingState.class) {
            int frameIndex = (int)(frameCount % spriteSequence.length);
            if (ghost.isFullyVanished()) {
                frameIndex = spriteSequence.length - 1;  // Stay on last frame
            }
            return spriteSequence[frameIndex];
        }

        // Normal animation for alive state
        return spriteSequence[(int)(frameCount % spriteSequence.length)];
    }

    @Override
    public void draw(Ghost element, LanternaGUI gui, long frameCount) {
        Sprite sprite = getSprite(element, frameCount);
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }

    }

