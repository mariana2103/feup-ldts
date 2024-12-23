package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.gameObjects.Lock;

public class LockViewer implements ElementViewer<Lock> {
    @Override
    public void draw(Lock lock, LanternaGUI gui, long frameCount) {
        gui.drawLock(lock.getPosition());
    }
}