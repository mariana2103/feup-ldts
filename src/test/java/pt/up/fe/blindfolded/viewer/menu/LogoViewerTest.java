package pt.up.fe.blindfolded.viewer.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class LogoViewerTest {

    private LogoViewer logoViewer;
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
        when(spriteLoader.getSprite("menu/logo.png")).thenReturn(sprite);

        // Initialize the LogoViewer
        logoViewer = new LogoViewer(spriteLoader);
    }

    @Test
    void testLogoViewerInitialization() throws IOException {
        // Verify that spriteLoader.getSprite was called with the correct argument
        verify(spriteLoader).getSprite("menu/logo.png");

        // Ensure the logoViewer is initialized correctly
        assertNotNull(logoViewer);
    }

    @Test
    void testDraw() {
        // Define the position
        int x = 10;
        int y = 20;

        // Call the draw method
        logoViewer.draw(gui, x, y);

        // Verify that sprite.draw was called with the correct parameters
        verify(sprite).draw(gui, x, y);
    }
}
