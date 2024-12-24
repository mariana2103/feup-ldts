package pt.up.fe.blindfolded.viewer.element;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.game.elements.dog.Dog;
import pt.up.fe.blindfolded.model.game.elements.dog.DogDirection;
import pt.up.fe.blindfolded.model.game.elements.dog.IdleState;
import pt.up.fe.blindfolded.model.game.elements.dog.WalkingState;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class DogViewerTest {

    private DogViewer dogViewer;
    private SpriteLoader spriteLoaderMock;
    private LanternaGUI guiMock;
    private Dog dogMock;
    private Sprite spriteMock;

    @BeforeEach
    void setUp() throws Exception {
        // Mock the dependencies
        spriteLoaderMock = mock(SpriteLoader.class);
        guiMock = mock(LanternaGUI.class);
        dogMock = mock(Dog.class);
        spriteMock = mock(Sprite.class);

        // Mock the SpriteLoader to return mocked sprites
        when(spriteLoaderMock.getSprite(anyString())).thenReturn(spriteMock);

        // Initialize DogViewer with the mocked SpriteLoader
        dogViewer = new DogViewer(spriteLoaderMock);
    }

    @Test
    void testDrawIdleStateLeft() throws IOException {
        // Arrange: Mock the dog in Idle state, facing left
        when(dogMock.getState()).thenReturn(new IdleState(DogDirection.LEFT));
        when(dogMock.getDirection()).thenReturn(DogDirection.LEFT);
        when(dogMock.getPosition()).thenReturn(new Position(10, 20));

        // Act: Call draw method with frameCount = 0
        dogViewer.draw(dogMock, guiMock, 0);

        // Assert: Verify the correct sprite is drawn
        verify(spriteLoaderMock).getSprite("sprites/dog/dog1_idle_1.png");
        verify(spriteMock).draw(guiMock, 10, 20);
    }

    @Test
    void testDrawWalkingStateLeft() throws IOException {
        // Arrange: Mock the dog in Walking state, facing left
        when(dogMock.getState()).thenReturn(new WalkingState(DogDirection.LEFT));
        when(dogMock.getDirection()).thenReturn(DogDirection.LEFT);
        when(dogMock.getPosition()).thenReturn(new Position(10, 20));

        // Act: Call draw method with frameCount = 1
        dogViewer.draw(dogMock, guiMock, 1);

        // Assert: Verify the correct sprite is drawn (2nd sprite for walking left)
        verify(spriteLoaderMock).getSprite("sprites/dog/dog1_move_2.png");
        verify(spriteMock).draw(guiMock, 10, 20);
    }

    @Test
    void testDrawWalkingStateRight() throws IOException {
        // Arrange: Mock the dog in Walking state, facing right
        when(dogMock.getState()).thenReturn(new WalkingState(DogDirection.RIGHT));
        when(dogMock.getDirection()).thenReturn(DogDirection.RIGHT);
        when(dogMock.getPosition()).thenReturn(new Position(10, 20));

        // Act: Call draw method with frameCount = 2
        dogViewer.draw(dogMock, guiMock, 2);

        // Assert: Verify the correct sprite is drawn (3rd sprite for walking right)
        verify(spriteLoaderMock).getSprite("sprites/dog/dog1_move_3_R.png");
        verify(spriteMock).draw(guiMock, 10, 20);
    }

}
