package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TileViewer implements ElementViewer<Tile> {
    private final Map<Character, Sprite> tileMap;

    public TileViewer(SpriteLoader spriteLoader) throws IOException {
        tileMap = new HashMap<>();
        tileMap.put('R', spriteLoader.getSprite("sprites/interior/bottom_left_corner.png"));
        tileMap.put('S', spriteLoader.getSprite("sprites/interior/bottom_middle.png"));
        tileMap.put('T', spriteLoader.getSprite("sprites/interior/bottom_right_corner.png"));
        tileMap.put('U', spriteLoader.getSprite("sprites/interior/floor_left_corner.png"));
        tileMap.put('V', spriteLoader.getSprite("sprites/interior/floor_right_corner.png"));
        tileMap.put('W', spriteLoader.getSprite("sprites/interior/floor_wall.png"));
        tileMap.put('X', spriteLoader.getSprite("sprites/interior/green_wall.png"));
        tileMap.put('A', spriteLoader.getSprite("sprites/interior/left_transition.png"));
        tileMap.put('B', spriteLoader.getSprite("sprites/interior/left_wall.png"));
        tileMap.put('C', spriteLoader.getSprite("sprites/interior/right_transition.png"));
        tileMap.put('D', spriteLoader.getSprite("sprites/interior/right_wall.png"));
        tileMap.put('E', spriteLoader.getSprite("sprites/interior/top_left_corner.png"));
        tileMap.put('F', spriteLoader.getSprite("sprites/interior/top_middle.png"));
        tileMap.put('G', spriteLoader.getSprite("sprites/interior/top_right_corner.png"));
        //not walls
        tileMap.put('Q', spriteLoader.getSprite("sprites/interior/black_outline.png"));
        tileMap.put('Y', spriteLoader.getSprite("sprites/interior/ground1.png"));
        tileMap.put('Z', spriteLoader.getSprite("sprites/interior/ground2.png"));
        //test
        tileMap.put('@', spriteLoader.getSprite("sprites/interior/rabeta.png"));

    }

    @Override
    public void draw(Tile element, LanternaGUI gui) {
        Sprite sprite = tileMap.get(element.getCharacter());
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }
}

