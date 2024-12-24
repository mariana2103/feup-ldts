package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;

import java.io.IOException;

/**
 * Abstract class that represents a viewer for different game states.
 * The specific implementation of drawing the state is left to subclasses.
 *
 * @param <T> The model associated with the state that will be visualized.
 */
public abstract class StateViewer<T> {

    // Constants for colors used throughout the class
    public static final TextColor SELECTED_COLOR = new TextColor.RGB(251, 251, 215);
    public static final TextColor NOT_SELECTED_COLOR = new TextColor.RGB(199, 186, 165);
    public static final TextColor BACKGROUND_COLOR = new TextColor.RGB(98, 84, 88);
    public static final TextColor FRAME_COLOR = new TextColor.RGB(251, 251, 215);
    public static final TextColor GAME_TEXT_COLOR = new TextColor.RGB(166, 167, 216);;

    // Color constants for specific game-related colors
    public static final TextColor RED = new TextColor.RGB(99, 16, 21);
    public static final TextColor GREEN = new TextColor.RGB(2, 100, 2);

    private final T model;

    /**
     * Constructs a StateViewer with the given model.
     *
     * @param model The model associated with this viewer.
     * @throws IllegalArgumentException if the model is null.
     */
    public StateViewer(T model) {
        if (model == null) {
            throw new IllegalArgumentException("Model cannot be null");
        }
        this.model = model;
    }

    /**
     * Returns the model associated with this viewer.
     *
     * @return The model associated with this viewer.
     */
    public T getModel() {
        return model;
    }

    /**
     * Abstract method for drawing the state on the given GUI.
     *
     * @param gui The GUI to draw the state on.
     * @throws IOException if an error occurs while drawing.
     */
    public abstract void draw(GUI gui) throws IOException;

    /**
     * Draws the background and frame for the state view.
     *
     * @param gui            The GUI to draw on.
     * @param frameColor     The color of the frame.
     * @param backgroundColor The color of the background.
     * @param frameHeight    The height of the frame.
     * @param frameWidth     The width of the frame.
     */
    protected void drawBackgroundAndFrame(GUI gui, TextColor frameColor, TextColor backgroundColor, int frameHeight, int frameWidth) {
        gui.drawRectangle(0, 0, gui.getWidth(), frameHeight, frameColor);
        gui.drawRectangle(0, gui.getHeight() - frameHeight, gui.getWidth(), frameHeight, frameColor);
        gui.drawRectangle(0, frameHeight, frameWidth, gui.getHeight() - 2 * frameHeight, frameColor);
        gui.drawRectangle(gui.getWidth() - frameWidth, frameHeight, frameWidth, gui.getHeight() - 2 * frameHeight, frameColor);
        gui.drawRectangle(frameWidth, frameHeight, gui.getWidth() - 2 * frameWidth, gui.getHeight() - 2 * frameHeight, backgroundColor);
    }
}
