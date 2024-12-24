package pt.up.fe.blindfolded.viewer.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class LifeViewerTest {

    private LifeViewer lifeViewer;
    private SpriteLoader spriteLoader;
    private Sprite sprite;
    private GUI gui;

    @BeforeEach
    void setUp() throws IOException {
        // Mock the dependencies
        spriteLoader = mock(SpriteLoader.class);
        sprite = mock(Sprite.class);
        gui = mock(GUI.class);

        // Mock the behavior of spriteLoader.getSprite
        when(spriteLoader.getSprite("menu/life.png")).thenReturn(sprite);

        // Initialize the LifeViewer
        lifeViewer = new LifeViewer(spriteLoader);
    }

    @Test
    void testLifeViewerInitialization() throws IOException {
        // Verify that spriteLoader.getSprite was called with the correct argument
        verify(spriteLoader).getSprite("menu/life.png");

        // Ensure the sprite is loaded
        assertNotNull(lifeViewer);
    }

    @Test
    void testDraw() {
        // Define the position
        int x = 5;
        int y = 10;

        // Call the draw method
        lifeViewer.draw(gui, x, y);

        // Verify that sprite.draw was called with the correct parameters
        verify(sprite).draw(gui, x, y);
    }
}
