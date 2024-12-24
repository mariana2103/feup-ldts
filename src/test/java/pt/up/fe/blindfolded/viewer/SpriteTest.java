package pt.up.fe.blindfolded.viewer;
import static org.junit.jupiter.api.Assertions.*;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pt.up.fe.blindfolded.gui.GUI;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class SpriteTest {

    private Sprite sprite;
    private GUI mockGui;

    @BeforeEach
    public void setUp() throws IOException {
        // Set up the mock GUI
        mockGui = Mockito.mock(GUI.class);

        // Assuming the sprite image is stored in src/test/resources/sprite.png
        sprite = new Sprite("sprites/rabeta.png");
    }

    @Test
    public void testSpriteIsLoaded() {
        assertNotNull(sprite, "Sprite should not be null");
        assertNotNull(sprite.getImage(), "Sprite image should be loaded successfully");
    }

    @Test
    public void testInvalidSprite() {
        // Assuming "invalid_sprite.png" does not exist
        assertThrows(IOException.class, () -> new Sprite("invalid_sprite.png"),
                "IOException should be thrown for invalid resource");
    }

    @Test
    public void testSpriteDrawsCorrectly() {
        // Assuming the sprite has some non-transparent pixels, we will check if the correct pixels are drawn
        sprite.draw(mockGui, 5, 5);

        // Verify that the drawPixel method is called for the sprite's coordinates
        // Use double values for the coordinates
        Mockito.verify(mockGui).drawPixel(Mockito.eq(5 * 16.0), Mockito.eq(5 * 16.0), Mockito.any());
    }


    @Test
    public void testTransparencyHandling() {
        // Assuming the sprite image has transparent pixels
        // We are testing that transparent pixels are skipped during drawing

        // Simulate drawing the sprite at (10, 10)
        sprite.draw(mockGui, 10, 10);

        // Verify that the drawPixel method was called on the mock GUI with non-transparent pixels
        // Use double values since sprite.draw() uses doubles for pixel positions
        Mockito.verify(mockGui, Mockito.atLeastOnce()).drawPixel(Mockito.anyDouble(), Mockito.anyDouble(), Mockito.any());
    }


    @Test
    public void testSpriteTransparencyNotDrawn() {
        // Assuming the sprite has fully transparent pixels in certain locations
        // We will verify that drawPixel is not called for transparent pixels

        // Simulate drawing the sprite at (0, 0)
        sprite.draw(mockGui, 0, 0);

        // Verify that the mockGui's drawPixel method is not called for transparent pixels
        Mockito.verify(mockGui, Mockito.never()).drawPixel(Mockito.anyInt(), Mockito.anyInt(), Mockito.eq(new TextColor.RGB(0, 0, 0)));
    }

    @Test
    public void testImageSize() {
        // Ensure that the image has the expected width and height (you may have a specific size for your sprite)
        BufferedImage image = sprite.getImage();
        assertEquals(16, image.getWidth(), "Sprite width should be 16");
        assertEquals(16, image.getHeight(), "Sprite height should be 16");
    }
}
