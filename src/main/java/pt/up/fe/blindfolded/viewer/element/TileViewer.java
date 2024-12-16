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
        tileMap.put('Q', Sprite.load("sprites/interior/black_outline"));
        tileMap.put('R', Sprite.load("sprites/interior/bottom_left_corner"));
        tileMap.put('S', Sprite.load("sprites/interior/bottom_middle"));
        tileMap.put('T', Sprite.load("sprites/interior/bottom_right_corner"));
        tileMap.put('U', Sprite.load("sprites/interior/floor_left_corner"));
        tileMap.put('V', Sprite.load("sprites/interior/floor_right_corner"));
        tileMap.put('W', Sprite.load("sprites/interior/floor_wall"));
        tileMap.put('X', Sprite.load("sprites/interior/green_wall"));
        tileMap.put('Y', Sprite.load("sprites/interior/ground1"));
        tileMap.put('Z', Sprite.load("sprites/interior/ground2"));
        tileMap.put('A', Sprite.load("sprites/interior/left_transition"));
        tileMap.put('B', Sprite.load("sprites/interior/left_wall"));
        tileMap.put('C', Sprite.load("sprites/interior/right_transition"));
        tileMap.put('D', Sprite.load("sprites/interior/right_wall"));
        tileMap.put('E', Sprite.load("sprites/interior/top_left_corner"));
        tileMap.put('F', Sprite.load("sprites/interior/top_middle"));
        tileMap.put('G', Sprite.load("sprites/interior/top_right_corner"));
    }

    @Override
    public void draw(Tile element, LanternaGUI gui) {
        Sprite sprite = tileMap.get(element.getCharacter());
        sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }
    }

