package pt.up.fe.blindfolded.viewer.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.menu.Menu;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;

import java.io.IOException;

import static org.mockito.Mockito.*;

class MenuViewerTest {

    private MenuViewer<Menu> menuViewer;
    private ViewerManager viewerManager;
    private EntryViewer entryViewer;
    private LogoViewer logoViewer;
    private GUI gui;
    private Menu menu;

    @BeforeEach
    void setUp() throws IOException {
        // Mock the dependencies
        viewerManager = mock(ViewerManager.class);
        entryViewer = mock(EntryViewer.class);
        logoViewer = mock(LogoViewer.class);
        gui = mock(GUI.class);
        menu = mock(Menu.class);

        // Mock the behavior of the viewerManager to return the mocked entryViewer and logoViewer
        when(viewerManager.getEntryViewer()).thenReturn(entryViewer);
        when(viewerManager.getLogoViewer()).thenReturn(logoViewer);

        // Initialize the MenuViewer
        menuViewer = new MenuViewer<>(menu, viewerManager);
    }

    @Test
    void testDraw_withLogo() throws IOException {
        // Mock the behavior of the menu
        when(menu.getNumberEntries()).thenReturn(3);
        when(menu.getEntry(0)).thenReturn("Start");
        when(menu.getEntry(1)).thenReturn("Options");
        when(menu.getEntry(2)).thenReturn("Exit");
        when(menu.isSelected(0)).thenReturn(true);
        when(menu.isSelected(1)).thenReturn(false);
        when(menu.isSelected(2)).thenReturn(false);
        when(menu.isLogo()).thenReturn(true);

        // Call the draw method
        menuViewer.draw(gui);

        // Verify the interactions
        verify(entryViewer, times(3)).draw(any(Position.class), anyString(), any(), eq(gui), eq(3));
        verify(logoViewer).draw(eq(gui), eq(5), eq(5));
        verify(gui).refresh();
    }

    @Test
    void testDraw_withoutLogo() throws IOException {
        // Mock the behavior of the menu
        when(menu.getNumberEntries()).thenReturn(3);
        when(menu.getEntry(0)).thenReturn("Start");
        when(menu.getEntry(1)).thenReturn("Options");
        when(menu.getEntry(2)).thenReturn("Exit");
        when(menu.isSelected(0)).thenReturn(true);
        when(menu.isSelected(1)).thenReturn(false);
        when(menu.isSelected(2)).thenReturn(false);
        when(menu.isLogo()).thenReturn(false);
        when(menu.getText()).thenReturn("YOU WON");

        // Call the draw method
        menuViewer.draw(gui);

        // Verify the interactions
        verify(entryViewer, times(3)).draw(any(Position.class), anyString(), any(), eq(gui), eq(3));
        verify(entryViewer).draw(eq(new Position(76, 120)), eq("YOU WON"), eq(StateViewer.GREEN), eq(gui), eq(2));
        verify(gui).refresh();
    }

    @Test
    void testDraw_withoutLogo_andTextNotWonLost() throws IOException {
        // Mock the behavior of the menu
        when(menu.getNumberEntries()).thenReturn(3);
        when(menu.getEntry(0)).thenReturn("Start");
        when(menu.getEntry(1)).thenReturn("Options");
        when(menu.getEntry(2)).thenReturn("Exit");
        when(menu.isSelected(0)).thenReturn(true);
        when(menu.isSelected(1)).thenReturn(false);
        when(menu.isSelected(2)).thenReturn(false);
        when(menu.isLogo()).thenReturn(false);
        when(menu.getText()).thenReturn("Some other text");

        // Call the draw method
        menuViewer.draw(gui);

        // Verify the interactions
        verify(entryViewer, times(3)).draw(any(Position.class), anyString(), any(), eq(gui), eq(3));
        verify(gui).refresh();
    }
}
