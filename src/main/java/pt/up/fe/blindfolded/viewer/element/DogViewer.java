package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.dog.IdleState;
import pt.up.fe.blindfolded.model.game.elements.dog.WalkingState;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.model.game.elements.winston.WinstonDirection;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DogViewer implements ElementViewer<Dog> {
    private final Map<Class<?>, Map<DogDirection, Sprite[]>> spriteMap;
    //IDLESTATE -> LEFT->SPRITE
    //WALKINGSTATE -> LEFT->SPRITE,RIGHT->SPRITE

        public DogViewer(SpriteLoader spriteLoader) throws IOException {
            spriteMap = new HashMap<>();

            //Map for IDLE SPRITES - only looks left once Idle, so only one direction
            Map<DogDirection, Sprite[]> idleSprites = new HashMap<>();
            idleSprites.put(DogDirection.LEFT, new Sprite[] {
                    spriteLoader.getSprite("sprites/dog/dog1_idle_1.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_idle_2.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_idle_3.png")
            });
            spriteMap.put(IdleState.class, idleSprites);

            //Map for WALKING SPRITES - only goes LEFT and RIGHT
            Map<DogDirection, Sprite[]> walkingSprites = new HashMap<>();
            walkingSprites.put(DogDirection.LEFT, new Sprite[] {
                    spriteLoader.getSprite("sprites/dog/dog1_move_1.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_move_2.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_move_3.png")
            });
            walkingSprites.put(DogDirection.RIGHT, new Sprite[] {
                    spriteLoader.getSprite("sprites/dog/dog1_move_1_R.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_move_2_R.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_move_3_R.png")
            });
            spriteMap.put(WalkingState.class, walkingSprites);
        }

    private Sprite getSprite(Dog dog, long frameCount){
        Class<?> stateClass = dog.getState().getClass(); //getting state (walking or idle)
        DogDirection direction = dog.getDirection();//getting direction of that state

        //Finding the right sprites map through the state
        Map<DogDirection, Sprite[]> stateSprites = spriteMap.get(stateClass);
        if (stateSprites == null) {
            return null;
        }
        //and through the direction
        Sprite[] spriteSequence = stateSprites.get(direction);
        if (spriteSequence == null) {
            return null;
        }
        return spriteSequence[(int)(frameCount % spriteSequence.length)];
        //framecount alternates between 0 and 1 for animations (stays in 0 if only one sprite)
    }


    @Override
    public void draw(Dog element, LanternaGUI gui, long frameCount) {
        Sprite sprite = getSprite(element, frameCount);

        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }
}

