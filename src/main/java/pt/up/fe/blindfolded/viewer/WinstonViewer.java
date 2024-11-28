package pt.up.fe.blindfolded.viewer;

import pt.up.fe.blindfolded.model.Winston;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.TerminalScreen;

public class WinstonViewer implements ElementViewer<Winston> {  // Implement the interface
    @Override
    public void draw(Winston winston, TerminalScreen screen) {  // Override the draw method
        screen.setCharacter(winston.getX(), winston.getY(), TextCharacter.fromCharacter('X')[0]);
    }
}

