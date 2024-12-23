package pt.up.fe.blindfolded.states;

import pt.up.fe.blindfolded.controller.Controller;
import pt.up.fe.blindfolded.controller.menu.MenuController;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.viewer.SpriteLoader;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;
import pt.up.fe.blindfolded.viewer.menu.LogoViewer;
import pt.up.fe.blindfolded.viewer.menu.MenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.FontFormatException;
import java.io.IOException;

public class MenuStateTest {

    private MenuState menuState;

    @BeforeEach
    public void setUp() throws IOException, FontFormatException {
        // Mock the dependencies
        Menu mockMenu = mock(Menu.class);
        SpriteLoader mockSpriteLoader = mock(SpriteLoader.class);

        // Initialize the MenuState
        menuState = new MenuState(mockMenu, mockSpriteLoader);
    }

    @Test
    public void testConstructor() {
        // Ensure the MenuState is initialized correctly
        assertNotNull(menuState, "MenuState should not be null");
        assertNotNull(menuState.getModel(), "Model should be initialized");
    }

    @Test
    public void testCreateStateViewer() throws IOException, FontFormatException {
        // Mock the ViewerManager
        ViewerManager mockViewerManager = mock(ViewerManager.class);

        // Mock the LogoViewer and EntryViewer that are used in MenuViewer
        LogoViewer mockLogoViewer = mock(LogoViewer.class);
        EntryViewer mockEntryViewer = mock(EntryViewer.class);

        // Mock the methods in ViewerManager to return the mocked LogoViewer and EntryViewer
        when(mockViewerManager.getLogoViewer()).thenReturn(mockLogoViewer);  // This should return LogoViewer, not MenuViewer
        when(mockViewerManager.getEntryViewer()).thenReturn(mockEntryViewer);

        // Now create the MenuState object, you will need to initialize the real MenuState object
        Menu mockMenu = mock(Menu.class);  // Mock the Menu model
        SpriteLoader mockSpriteLoader = mock(SpriteLoader.class);  // Mock the SpriteLoader
        MenuState menuState = new MenuState(mockMenu, mockSpriteLoader);  // Create the MenuState object with mocked dependencies

        // Call createStateViewer
        MenuViewer<Menu> menuViewer = (MenuViewer<Menu>) menuState.createStateViewer(mockViewerManager);  // Should return a MenuViewer

        // Verify that the returned viewer is an instance of MenuViewer
        assertNotNull(menuViewer, "The viewer should be an instance of MenuViewer");
    }







    @Test
    public void testGetController() throws IOException, FontFormatException {
        // Create a mock or actual Menu instance
        Menu mockMenu = mock(Menu.class);

        // Create a mock SpriteLoader or use a real one if needed
        SpriteLoader mockSpriteLoader = mock(SpriteLoader.class);

        // Create an instance of MenuState
        MenuState menuState = new MenuState(mockMenu, mockSpriteLoader);

        // Get the controller from the MenuState instance
        Controller<Menu> controller = menuState.getController();

        // Verify the controller is not null
        assertNotNull(controller, "Controller should not be null");

        // Verify that the returned controller is an instance of MenuController
        assertInstanceOf(MenuController.class, controller, "Controller should be an instance of MenuController");
    }
}

