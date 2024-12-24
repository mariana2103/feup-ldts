package pt.up.fe.blindfolded.viewer;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Replaces a loader method in the sprite class for simplicity in further implementations
public class SpriteLoader {
    private final Map<String, Sprite> spriteMap; // String is the resource path, Sprite is the corresponding PNG

    public SpriteLoader() {
        // Using ConcurrentHashMap for thread-safety
        spriteMap = new ConcurrentHashMap<>();
    }

    public Sprite getSprite(String filepath) throws IOException {
        return spriteMap.computeIfAbsent(filepath, path -> {
            try {
                return new Sprite(filepath);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load sprite: " + filepath, e);
            }
        });
    }
}
