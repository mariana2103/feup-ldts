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
        wallMap.put('n', spriteLoader.getSprite("sprites/interior/floor_wall.png"));
        wallMap.put('X', spriteLoader.getSprite("sprites/interior/green_wall.png"));
        wallMap.put('A', spriteLoader.getSprite("sprites/interior/left_transition.png"));
        wallMap.put('B', spriteLoader.getSprite("sprites/interior/left_wall.png"));
        wallMap.put('C', spriteLoader.getSprite("sprites/interior/right_transition.png"));
        wallMap.put('D', spriteLoader.getSprite("sprites/interior/right_wall.png"));
        wallMap.put('E', spriteLoader.getSprite("sprites/interior/top_left_corner.png"));
        wallMap.put('F', spriteLoader.getSprite("sprites/interior/top_middle.png"));
        wallMap.put('G', spriteLoader.getSprite("sprites/interior/top_right_corner.png"));
        wallMap.put('W', spriteLoader.getSprite("sprites/interior/janela_bottom_left.png"));
        wallMap.put('f', spriteLoader.getSprite("sprites/interior/janela_bottom_middle.png"));
        wallMap.put('g', spriteLoader.getSprite("sprites/interior/janela_bottom_right.png"));
        wallMap.put('i', spriteLoader.getSprite("sprites/interior/janela_top_left.png"));
        wallMap.put('j', spriteLoader.getSprite("sprites/interior/janela_top_middle.png"));
        wallMap.put('k', spriteLoader.getSprite("sprites/interior/janela_top_right.png"));
        wallMap.put('t', spriteLoader.getSprite("sprites/interior/ground_blood.png"));
        //
        wallMap.put('w', spriteLoader.getSprite("sprites/interior/vertical_bottom_left.png"));
        wallMap.put('x', spriteLoader.getSprite("sprites/interior/vertical_bottom_middle.png"));
        wallMap.put('y', spriteLoader.getSprite("sprites/interior/vertical_bottom_right.png"));
        wallMap.put('z', spriteLoader.getSprite("sprites/interior/vertical_bottom_right_gr.png"));
        wallMap.put('1', spriteLoader.getSprite("sprites/interior/vertical_top_left.png"));
        wallMap.put('2', spriteLoader.getSprite("sprites/interior/vertical_top_middle.png"));
        wallMap.put('3', spriteLoader.getSprite("sprites/objects/plant.png"));
        wallMap.put('4', spriteLoader.getSprite("sprites/objects/box_16x16.png"));
        wallMap.put('8', spriteLoader.getSprite("sprites/interior/wall_ornament.png"));
        wallMap.put('9', spriteLoader.getSprite("sprites/interior/wall_ornament2.png"));
        wallMap.put('0', spriteLoader.getSprite("sprites/textbox_aka_sofatable/sofa_left_corner.png"));
        wallMap.put('!', spriteLoader.getSprite("sprites/textbox_aka_sofatable/sofa_top_line.png"));
        wallMap.put('#', spriteLoader.getSprite("sprites/textbox_aka_sofatable/sofa_right_corner.png"));
        wallMap.put('$', spriteLoader.getSprite("sprites/textbox_aka_sofatable/sofa_left.png"));
        wallMap.put('%', spriteLoader.getSprite("sprites/textbox_aka_sofatable/sofa_right.png"));
        wallMap.put('(', spriteLoader.getSprite("sprites/interior/table_left.png"));
        wallMap.put(')', spriteLoader.getSprite("sprites/interior/table_right.png"));
        wallMap.put('+', spriteLoader.getSprite("sprites/textbox_aka_sofatable/table_left.png"));
        wallMap.put(',', spriteLoader.getSprite("sprites/textbox_aka_sofatable/table_left_pe.png"));
        wallMap.put('-', spriteLoader.getSprite("sprites/textbox_aka_sofatable/table_right.png"));
        wallMap.put('.', spriteLoader.getSprite("sprites/textbox_aka_sofatable/table_right_pe.png"));
        wallMap.put('<', spriteLoader.getSprite("sprites/textbox_aka_sofatable/plate1.png"));
        wallMap.put('>', spriteLoader.getSprite("sprites/textbox_aka_sofatable/plate2.png"));
        wallMap.put('@', spriteLoader.getSprite("sprites/textbox_aka_sofatable/towel.png"));
        wallMap.put('~', spriteLoader.getSprite("sprites/textbox_aka_sofatable/textbox_bottom_line.png"));
        wallMap.put('"', spriteLoader.getSprite("sprites/interior/armario_1.png"));
        wallMap.put('&', spriteLoader.getSprite("sprites/interior/armario_2.png"));
        wallMap.put('/', spriteLoader.getSprite("sprites/interior/armario_3.png"));
        wallMap.put(':', spriteLoader.getSprite("sprites/interior/armario_4.png"));
        wallMap.put(';', spriteLoader.getSprite("sprites/interior/armario_5.png"));
        wallMap.put('=', spriteLoader.getSprite("sprites/interior/armario_6.png"));
        wallMap.put('?', spriteLoader.getSprite("sprites/interior/cabinet_bottom.png"));
        wallMap.put('N', spriteLoader.getSprite("sprites/interior/cabinet_top.png"));
        wallMap.put('[', spriteLoader.getSprite("sprites/interior/fridge.png"));

        //garden
        wallMap.put('M', spriteLoader.getSprite("sprites/garden/garden_fence_left.png"));
        wallMap.put('a', spriteLoader.getSprite("sprites/garden/tree_bottom.png"));
        wallMap.put('b', spriteLoader.getSprite("sprites/garden/tree_top.png"));
        wallMap.put('d', spriteLoader.getSprite("sprites/garden/flores.png"));
        wallMap.put('e', spriteLoader.getSprite("sprites/garden/sign_onground.png"));
        wallMap.put('*', spriteLoader.getSprite("sprites/garden/doghouse.png"));

    }

    @Override
    public void draw(Wall element, LanternaGUI gui, long FrameCount) {
        Sprite sprite = wallMap.get(element.getCharacter());
        if (sprite != null) {
            sprite.draw(gui, element.getPosition().getX(), element.getPosition().getY());
        }

    }
}