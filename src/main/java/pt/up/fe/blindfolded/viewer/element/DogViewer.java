package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.Dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.Dog.DogState;
import pt.up.fe.blindfolded.model.game.elements.winston.IdleState;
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

            //Map for IDLE SPRITES - only looks left once idle
            Map<DogDirection, Sprite[]> idleSprites = new HashMap<>();
            idleSprites.put(DogDirection.LEFT, new Sprite[] {
                    spriteLoader.getSprite("sprites/dog/dog1_idle_1.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_idle_2.png"),
                    spriteLoader.getSprite("sprites/dog/dog1_idle_3.png")
            });

            spriteMap.put(IdleState.class, idleSprites);
        }


    @Override
    public void draw(Dog element, LanternaGUI gui, long frameCount) {
    }
}
