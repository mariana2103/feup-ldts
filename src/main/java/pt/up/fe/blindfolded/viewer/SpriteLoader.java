package pt.up.fe.blindfolded.viewer;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

//replaces a loader method in the sprite class for simplicity in further implementations
public class SpriteLoader {
    private final Map<String, Sprite> spriteMap; //String is the resource path, sprite is the corresponding png;

    public SpriteLoader() {
        spriteMap = new HashMap<>();
    }

    public Sprite getSprite(String filepath) throws IOException {
        if (!spriteMap.containsKey(filepath)) {
            spriteMap.put(filepath, new Sprite(filepath));
        }
        return spriteMap.get(filepath);
    }
}
