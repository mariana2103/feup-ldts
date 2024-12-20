package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.model.game.elements.Wall;
import pt.up.fe.blindfolded.model.game.elements.winston.Winston;
import pt.up.fe.blindfolded.viewer.Sprite;
import pt.up.fe.blindfolded.viewer.SpriteLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class WallViewer implements ElementViewer<Wall> {
    private final Map<Character, Sprite> wallMap;

    public WallViewer(SpriteLoader spriteLoader) throws IOException {
        wallMap = new HashMap<>();
        //interior
        wallMap.put('Q', spriteLoader.getSprite("sprites/interior/black_outline.png"));
        wallMap.put('R', spriteLoader.getSprite("sprites/interior/bottom_left_corner.png"));
        wallMap.put('S', spriteLoader.getSprite("sprites/interior/bottom_middle.png"));
        wallMap.put('T', spriteLoader.getSprite("sprites/interior/bottom_right_corner.png"));
        wallMap.put('U', spriteLoader.getSprite("sprites/interior/floor_left_corner.png"));
        wallMap.put('V', spriteLoader.getSprite("sprites/interior/floor_right_corner.png"));
        wallMap.put('d', spriteLoader.getSprite("sprites/interior/floor_wall.png"));
        wallMap.put('X', spriteLoader.getSprite("sprites/interior/green_wall.png"));
        wallMap.put('A', spriteLoader.getSprite("sprites/interior/left_transition.png"));
        wallMap.put('B', spriteLoader.getSprite("sprites/interior/left_wall.png"));
        wallMap.put('C', spriteLoader.getSprite("sprites/interior/right_transition.png"));
        wallMap.put('D', spriteLoader.getSprite("sprites/interior/right_wall.png"));
        wallMap.put('E', spriteLoader.getSprite("sprites/interior/top_left_corner.png"));
        wallMap.put('F', spriteLoader.getSprite("sprites/interior/top_middle.png"));
        wallMap.put('G', spriteLoader.getSprite("sprites/interior/top_right_corner.png"));
        //garden
        wallMap.put('M', spriteLoader.getSprite("sprites/garden/garden_fence_left.png"));
        wallMap.put('a', spriteLoader.getSprite("sprites/garden/tree_bottom.png"));
        wallMap.put('b', spriteLoader.getSprite("sprites/garden/tree_top.png"));
        wallMap.put('e', spriteLoader.getSprite("sprites/garden/wall_outside_floor.png"));
        wallMap.put('u', spriteLoader.getSprite("sprites/garden/wall_outside.png"));

        //mansion door - a parte inferior terá que ser objecto interagivel
        wallMap.put('i', spriteLoader.getSprite("sprites/garden/door_1.png"));
        wallMap.put('j', spriteLoader.getSprite("sprites/garden/door_2.png"));
        wallMap.put('k', spriteLoader.getSprite("sprites/garden/door_3.png"));
        wallMap.put('l', spriteLoader.getSprite("sprites/garden/door_4.png"));
        wallMap.put('m', spriteLoader.getSprite("sprites/garden/door_5.png"));
        wallMap.put('n', spriteLoader.getSprite("sprites/garden/door_6.png")); //should be object
        wallMap.put('o', spriteLoader.getSprite("sprites/garden/door_7.png"));
        wallMap.put('p', spriteLoader.getSprite("sprites/garden/door_8.png"));
        wallMap.put('q', spriteLoader.getSprite("sprites/garden/door_9.png")); //should be object
        wallMap.put('r', spriteLoader.getSprite("sprites/garden/door_10.png"));
        wallMap.put('s', spriteLoader.getSprite("sprites/garden/door_11.png"));
        wallMap.put('t', spriteLoader.getSprite("sprites/garden/door_12.png"));

    }

    @Override
    public void draw(Wall element, LanternaGUI gui, long FrameCount) {
        Sprite sprite = wallMap.get(element.getCharacter());
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }

    }
}