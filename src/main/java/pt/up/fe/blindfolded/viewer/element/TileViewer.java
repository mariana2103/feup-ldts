package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.room.Tile;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TileViewer implements ElementViewer<Tile> {
    private final Map<Character, Sprite> tileMap;

    public TileViewer(SpriteLoader spriteLoader) throws IOException {
        tileMap = new HashMap<>();
        //interior
        tileMap.put('q', spriteLoader.getSprite("sprites/interior/black_outline.png"));
        tileMap.put('Y', spriteLoader.getSprite("sprites/interior/ground1.png"));
        tileMap.put('Z', spriteLoader.getSprite("sprites/interior/ground2.png"));
        tileMap.put('l', spriteLoader.getSprite("sprites/interior/tapete_bottom_right_corner.png"));
        tileMap.put('m', spriteLoader.getSprite("sprites/interior/tapete_corner_left.png"));
        tileMap.put('s', spriteLoader.getSprite("sprites/interior/tapete_middle_bottom.png"));
        tileMap.put('o', spriteLoader.getSprite("sprites/interior/tapete_top_left.png"));
        tileMap.put('p', spriteLoader.getSprite("sprites/interior/tapete_top_middle.png"));
        tileMap.put('r', spriteLoader.getSprite("sprites/interior/tapete_top_right.png"));
        tileMap.put('u', spriteLoader.getSprite("sprites/interior/tapete_left_middle.png"));
        tileMap.put('v', spriteLoader.getSprite("sprites/interior/tapete_middle_right.png"));
        tileMap.put('5', spriteLoader.getSprite("sprites/interior/tapete_meio_left.png"));
        tileMap.put('6', spriteLoader.getSprite("sprites/interior/tapete_verde.png"));
        tileMap.put('7', spriteLoader.getSprite("sprites/interior/tapete_meio_right.png"));
        //garden
        tileMap.put('H', spriteLoader.getSprite("sprites/garden/garden_ground_base.png"));
        tileMap.put('I', spriteLoader.getSprite("sprites/garden/garden_ground_grass.png"));
        tileMap.put('J', spriteLoader.getSprite("sprites/garden/garden_path_left.png"));
        tileMap.put('K', spriteLoader.getSprite("sprites/garden/garden_path_right.png"));
        tileMap.put('L', spriteLoader.getSprite("sprites/garden/path_middle.png"));
        tileMap.put('O', spriteLoader.getSprite("sprites/garden/fence_end_left.png"));
        tileMap.put('P', spriteLoader.getSprite("sprites/garden/fence_end_right.png"));
        tileMap.put('c', spriteLoader.getSprite("sprites/garden/hole.png"));

    }

    @Override
    public void draw(Tile element, LanternaGUI gui, long FrameCount) {
        Sprite sprite = tileMap.get(element.getCharacter());
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }
}

