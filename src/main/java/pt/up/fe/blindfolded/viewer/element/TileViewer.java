package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.Tile;
import pt.up.fe.blindfolded.viewer.Sprite;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TileViewer implements ElementViewer<Tile> {
    private final Map<Character, Sprite> tileMap;

    public TileViewer() throws IOException {
        tileMap = new HashMap<>();
        tileMap.put('Q', Sprite.load("sprites/interior/black_outline.png"));
        tileMap.put('R', Sprite.load("sprites/interior/bottom_left_corner.png"));
        tileMap.put('S', Sprite.load("sprites/interior/bottom_middle.png"));
        tileMap.put('T', Sprite.load("sprites/interior/bottom_right_corner.png"));
        tileMap.put('U', Sprite.load("sprites/interior/floor_left_corner.png"));
        tileMap.put('V', Sprite.load("sprites/interior/floor_right_corner.png"));
        tileMap.put('W', Sprite.load("sprites/interior/floor_wall.png"));
        tileMap.put('X', Sprite.load("sprites/interior/green_wall.png"));
        tileMap.put('Y', Sprite.load("sprites/interior/ground1.png"));
        tileMap.put('Z', Sprite.load("sprites/interior/ground2.png"));
        tileMap.put('A', Sprite.load("sprites/interior/left_transition.png"));
        tileMap.put('B', Sprite.load("sprites/interior/left_wall.png"));
        tileMap.put('C', Sprite.load("sprites/interior/right_transition.png"));
        tileMap.put('D', Sprite.load("sprites/interior/right_wall.png"));
        tileMap.put('E', Sprite.load("sprites/interior/top_left_corner.png"));
        tileMap.put('F', Sprite.load("sprites/interior/top_middle.png"));
        tileMap.put('G', Sprite.load("sprites/interior/top_right_corner.png"));
    }

    @Override
    public void draw(Tile element, LanternaGUI gui) {
        Sprite sprite = tileMap.get(element.getCharacter());
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }
    }

