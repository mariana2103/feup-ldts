package pt.up.fe.blindfolded.viewer;

import com.googlecode.lanterna.TextColor;
import pt.up.fe.blindfolded.gui.GUI;


import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public class Sprite {
    private final BufferedImage image;

    // Constructor
    /*public Sprite(BufferedImage image) {
        this.image = image;
    }*/

    // Static method to load a sprite
    /*public static Sprite load(String filepath) throws IOException {
        URL resource = Sprite.class.getClassLoader().getResource(filepath);

        if (resource == null) {
            throw new IOException("Resource not found: " + filepath);
        }
        BufferedImage image = ImageIO.read(resource);
        return new Sprite(image);
    }*/
    public Sprite (String Location) throws IOException {
        URL reference = getClass().getClassLoader().getResource(Location);
        this.image = ImageIO.read(Objects.requireNonNull(reference));
    }

    // Getter for the image
    public BufferedImage getImage() {
        return image;
    }

    // Draw method
    public void draw(GUI gui, double x, double y) {
        for (int dx = 0; dx < image.getWidth(); dx++) {
            for (int dy = 0; dy < image.getHeight(); dy++) {
                int ARGB = image.getRGB(dx, dy);
                if (getTransparency(ARGB) == 0) continue;
                gui.drawPixel((x + dx) * 16, (y + dy) * 16, getRGB(ARGB));
            }
        }
    }

    // Helper method to extract transparency
    private int getTransparency(int ARGB) {
        return ARGB >> 24 & 0xFF; // Extract the alpha component
    }

    // Helper method to convert ARGB to Lanterna TextColor
    private TextColor getRGB(int ARGB) {
        int red = ARGB >> 16 & 0xFF;
        int green = ARGB >> 8 & 0xFF;
        int blue = ARGB & 0xFF;
        return new TextColor.RGB(red, green, blue);
    }
}
