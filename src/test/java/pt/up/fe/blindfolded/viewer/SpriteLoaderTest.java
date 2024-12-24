package pt.up.fe.blindfolded.viewer;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class SpriteLoaderTest {

    private SpriteLoader spriteLoader;

    @BeforeEach
    public void setUp() {
        spriteLoader = new SpriteLoader();
    }

    @Test
    public void testGetSprite_LoadsSprite() throws IOException {
        // Assuming "sprite.png" is a valid file path to a sprite image.
        String filePath = "sprites/rabeta.png";
        Sprite sprite = spriteLoader.getSprite(filePath);

        assertNotNull(sprite, "Sprite should not be null");
    }

    @Test
    public void testGetSprite_CachesSprite() throws IOException {
        String filePath = "sprites/rabeta.png";

        // First call to load the sprite
        Sprite sprite1 = spriteLoader.getSprite(filePath);

        // Second call should return the same object
        Sprite sprite2 = spriteLoader.getSprite(filePath);

        assertSame(sprite1, sprite2, "The same sprite should be returned from cache");
    }

    @Test
    public void testGetSprite_ThrowsRuntimeException_WhenSpriteNotFound() {
        // Assuming "nonexistent.png" doesn't exist.
        String filePath = "nonexistent.png";

        assertThrows(RuntimeException.class, () -> {
            spriteLoader.getSprite(filePath);
        }, "RuntimeException should be thrown when sprite cannot be loaded");
    }


}
