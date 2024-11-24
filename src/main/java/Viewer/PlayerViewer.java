package Viewer;


import Model.Winston;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;


public class PlayerViewer {
    public void draw(TerminalScreen screen, Winston winston) throws IOException {
        screen.setCharacter(winston.getX(), winston.getY(), TextCharacter.fromCharacter('X')[0]);
    }
}
