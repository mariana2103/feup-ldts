package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;

import java.io.IOException;

public abstract class StateViewer<T> {
    public static final TextColor selectedColor = new TextColor.RGB(251, 251, 215);
    public static final TextColor notSelectedColor = new TextColor.RGB(199, 186, 165);
    public static final TextColor backgroundColor = new TextColor.RGB(98, 84, 88);
    public static final TextColor frameColor = new TextColor.RGB(251, 251, 215);
    protected static TextColor Red = new TextColor.RGB(99, 16, 21);
    protected static TextColor Green = new TextColor.RGB(2,100,2);
    protected static TextColor GameTextColor = new TextColor.RGB(166, 167, 216);
    private final T model;

    public StateViewer(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void draw(GUI gui) throws IOException;

    protected void drawBackgroundAndFrame(GUI gui, TextColor frameColor, TextColor backgroundColor) {
        gui.drawRectangle(0, 0, gui.getWidth(), 3, frameColor);
        gui.drawRectangle(0, gui.getHeight() - 1, gui.getWidth(), 3, frameColor);
        gui.drawRectangle(0, 1, 1, gui.getHeight() - 2, frameColor);
        gui.drawRectangle(gui.getWidth() - 1, 1, 1, gui.getHeight() - 2, frameColor);
        gui.drawRectangle(1, 1, gui.getWidth() - 2, gui.getHeight() - 2, backgroundColor);
    }
}