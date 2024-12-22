package pt.up.fe.blindfolded.viewer.menu;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

public class LogoViewer {
    private final Sprite sprite;

    public LogoViewer(SpriteLoader spriteLoader) throws IOException {
        this.sprite = spriteLoader.getSprite("menu/logo.png");
    }

    public void draw(GUI gui, int x, int y) {
        sprite.draw(gui, x, y);
    }
}
