package pt.up.fe.blindfolded.model.menu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

class MenuTest {

    private Menu menu;

    @BeforeEach
    void setUp() {
        // Create a sample menu with some entries for testing
        menu = new Menu("Main Menu", Arrays.asList("Start", "Control", "Exit"));
    }

    @Test
    void testNextEntry() {
        // Initially, the current entry should be 0 (Start)
        assertEquals("Start", menu.getEntry(0));

        // Call nextEntry and check that the current entry has moved to "Control"
        menu.nextEntry();
        assertEquals("Control", menu.getEntry(1));

        // Call nextEntry again and check that the current entry has moved to "Exit"
        menu.nextEntry();
        assertEquals("Exit", menu.getEntry(2));

        // Calling nextEntry again should wrap around to "Start"
        menu.nextEntry();
        assertEquals("Start", menu.getEntry(0));
    }

    @Test
    void testPreviousEntry() {
        // Initially, the current entry should be "Start"
        assertEquals("Start", menu.getEntry(0));

        // Call previousEntry and check that the current entry has moved to "Exit"
        menu.previousEntry();
        assertEquals("Exit", menu.getEntry(2));

        // Call previousEntry again and check that the current entry has moved to "Control"
        menu.previousEntry();
        assertEquals("Control", menu.getEntry(1));

        // Calling previousEntry again should wrap around to "Start"
        menu.previousEntry();
        assertEquals("Start", menu.getEntry(0));
    }

    @Test
    void testIsSelected() {
        // Test that the initially selected entry is "Start" (index 0)
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedControl());
        assertFalse(menu.isSelectedExit());

        // Call nextEntry and check that the selected entry is now "Control" (index 1)
        menu.nextEntry();
        assertFalse(menu.isSelectedStart());
        assertTrue(menu.isSelectedControl());
        assertFalse(menu.isSelectedExit());

        // Call nextEntry again and check that the selected entry is now "Exit" (index 2)
        menu.nextEntry();
        assertFalse(menu.isSelectedStart());
        assertFalse(menu.isSelectedControl());
        assertTrue(menu.isSelectedExit());
    }

    @Test
    void testIsSelectedExit() {
        // Initially, "Exit" should not be selected
        assertFalse(menu.isSelectedExit());

        // Move to "Exit" and check if it's selected
        menu.nextEntry();
        menu.nextEntry();
        assertTrue(menu.isSelectedExit());
    }

    @Test
    void testIsSelectedControl() {
        // Initially, "Control" should not be selected
        assertFalse(menu.isSelectedControl());

        // Move to "Control" and check if it's selected
        menu.nextEntry();
        assertTrue(menu.isSelectedControl());
    }

    @Test
    void testIsSelectedStart() {
        // Initially, "Start" should be selected
        assertTrue(menu.isSelectedStart());

        // Move to "Control" and check if "Start" is no longer selected
        menu.nextEntry();
        assertFalse(menu.isSelectedStart());

        // Move back to "Start" and check if it is selected again
        menu.previousEntry();
        assertTrue(menu.isSelectedStart());
    }

    @Test
    void testGetText() {
        // The text should return the title of the menu ("Main Menu" in this case)
        assertEquals("Main Menu", menu.getText());
    }

    @Test
    void testIsLogo() {
        // Check that isLogo returns true for a normal menu
        assertTrue(menu.isLogo());

        // Create a menu with a text "YOU LOST"
        Menu lostMenu = new Menu("YOU LOST", Arrays.asList("Start", "Exit"));

        // Check that isLogo returns false for "YOU LOST" and "YOU WON"
        assertFalse(lostMenu.isLogo());

        Menu wonMenu = new Menu("YOU WON", Arrays.asList("Start", "Exit"));
        assertFalse(wonMenu.isLogo());
    }

    @Test
    void testGetNumberEntries() {
        // The number of entries in the menu should be the size of the entries list
        assertEquals(3, menu.getNumberEntries());

        // Test with a different list of entries
        Menu newMenu = new Menu("Options", Arrays.asList("Sound", "Graphics", "Controls"));
        assertEquals(3, newMenu.getNumberEntries());
    }
}
