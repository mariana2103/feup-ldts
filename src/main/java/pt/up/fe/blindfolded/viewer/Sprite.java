package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;


import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class Sprite {
    private final BufferedImage image;

    public Sprite(String location) throws IOException {
        URL reference = getClass().getClassLoader().getResource(location);
        if (reference == null) {
            throw new IOException("Resource not found: " + location);
        }
        this.image = ImageIO.read(reference);
    }

    // Getter for the image
    public BufferedImage getImage() {
        return image;
    }

    // Draw method
    public void draw(GUI gui, double x, double y) {
        for (int dy = 0; dy < image.getHeight(); dy++) {
            for (int dx = 0; dx < image.getWidth(); dx++) {
                int argb = image.getRGB(dx, dy);
                if (getTransparency(argb) == 0) continue;  // Skip fully transparent pixels
                gui.drawPixel(x * 16 + dx, y * 16 + dy, convertToTextColor(argb));
            }
        }
    }

    // Helper method to extract transparency (alpha channel)
    private int getTransparency(int argb) {
        return (argb >> 24) & 0xFF;  // Extract the alpha component
    }

    // Helper method to convert ARGB to Lanterna TextColor
    private TextColor convertToTextColor(int argb) {
        int red = (argb >> 16) & 0xFF;
        int green = (argb >> 8) & 0xFF;
        int blue = argb & 0xFF;
        return new TextColor.RGB(red, green, blue);
    }
}
