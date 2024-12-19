package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
import pt.up.fe.blindfolded.model.game.elements.winston.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.awt.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class WinstonViewer implements ElementViewer<Winston> {
    private final Map<Class<?>, Map<WinstonDirection, Sprite[]>> spriteMap;
    private final SpriteLoader spriteLoader; //for rabeta testing


    public WinstonViewer(SpriteLoader spriteLoader) throws IOException {
        this.spriteLoader = spriteLoader;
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

    private Sprite getSprite(Winston element, long frameCount){
        Class<?> stateClass = element.getState().getClass(); //getting state (walking or idle)
        WinstonDirection direction = element.getCurrentDirection();//getting direction of that state

        /*System.out.println("---Debug Info---");
        System.out.println("State: " + stateClass.getName());
        System.out.println("Direction: " + direction);
        System.out.println("Sprite Map Keys: " + spriteMap.keySet());
        */

        //Finding the right sprites map through the state
        Map<WinstonDirection, Sprite[]> stateSprites = spriteMap.get(stateClass);
        if (stateSprites == null) {
            return null;
        }
        /*
        System.out.println("Available directions for state: " + stateSprites.keySet());
        */

        //and through the direction
        Sprite[] spriteSequence = stateSprites.get(direction);
        if (spriteSequence == null) {
            return null;
        }
        return spriteSequence[(int)(frameCount % spriteSequence.length)];
        //framecount alternates between 0 and 1 for animations (stays in 0 if only one sprite)
    }

    @Override
    public void draw(Winston element, LanternaGUI gui, long frameCount) {
        Sprite sprite = getSprite(element, frameCount);

        if (sprite == null) {
            System.out.println("No sprite found for Winston's state: " + element.getState().getClass().getSimpleName());
            try {
                // Load and draw the fallback "rabeta" sprite
                Sprite rabetaSprite = spriteLoader.getSprite("sprites/rabeta.png"); // Ensure the path is correct
                rabetaSprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
            } catch (IOException e) {
                System.out.println("Error loading rabeta sprite: " + e.getMessage());
            }
        } else {
            // If the sprite is found for Winston's state, draw it
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
        }
    }