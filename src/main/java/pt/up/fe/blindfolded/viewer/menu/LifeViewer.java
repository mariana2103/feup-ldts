package pt.up.fe.blindfolded.viewer.menu;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;

public class LifeViewer {

    private final Sprite sprite;

    public LifeViewer(SpriteLoader spriteLoader) throws IOException {
        this.sprite = spriteLoader.getSprite("menu/life.png");
    }

    public void draw(GUI gui, int x, int y) {
        sprite.draw(gui, x, y);
    }
}
