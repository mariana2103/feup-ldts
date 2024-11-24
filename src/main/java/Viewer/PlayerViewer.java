package Viewer;


import Model.Winston;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

import java.io.IOException;


public class PlayerViewer implements ElementViewer<Winston> {  // Implement the interface
    @Override
    public void draw(Winston winston, TerminalScreen screen) {  // Override the draw method
        screen.setCharacter(winston.getX(), winston.getY(), TextCharacter.fromCharacter('X')[0]);
    }
}

