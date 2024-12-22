package pt.up.fe.blindfolded.viewer.text;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class GameTextViewer implements TextViewer {
    // Default character size
    private final int baseCharWidth = 6;
    private final int baseCharHeight = 6;

    private final Font font;

    public GameTextViewer() throws IOException, FontFormatException {
        // Load the font using InputStream
        InputStream fontStream = getClass().getClassLoader().getResourceAsStream("fonts/square.ttf");

        // Load the font using java.awt.Font
        assert fontStream != null;
        this.font = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(24f); // Default size (can be adjusted dynamically)
    }

    @Override
    public void draw(char character, double x, double y, TextColor foregroundColor, GUI gui, int sizeMultiplier) {
        // Calculate the new character width and height based on the multiplier
        int charWidth = baseCharWidth * sizeMultiplier;
        int charHeight = baseCharHeight * sizeMultiplier;

        // Create an offscreen BufferedImage to render the character
        BufferedImage img = new BufferedImage(charWidth, charHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics g = img.getGraphics();

        // Set the font size based on the multiplier
        g.setFont(font.deriveFont((6f * sizeMultiplier)));  // Adjust the font size dynamically
        g.setColor(java.awt.Color.BLACK); // You can use `foregroundColor` here if needed

        // Draw the character into the image
        g.drawString(String.valueOf(character), 0, charHeight);  // The y-position is adjusted based on the size

        // Now draw the pixels from the BufferedImage
        for (int dy = 0; dy < charHeight; dy++) {
            for (int dx = 0; dx < charWidth; dx++) {
                int pixel = img.getRGB(dx, dy);
                if ((pixel >> 24) != 0) {  // If the pixel is not transparent
                    gui.drawPixel(x + dx, y + dy, foregroundColor);
                }
            }
        }
    }

    @Override
    public void draw(String string, double x, double y, TextColor foregroundColor, GUI gui, int sizeMultiplier) {
        // Calculate the new character width and height based on the multiplier
        int charWidth = baseCharWidth * sizeMultiplier;
        int charHeight = baseCharHeight * sizeMultiplier;

        for (int i = 0; i < string.length(); i++) {
            int spacing = 1;
            int xOffset = i * (charWidth + spacing);  // Adjust spacing if needed
            draw(string.charAt(i), x + xOffset, y, foregroundColor, gui, sizeMultiplier);
        }
    }
}

