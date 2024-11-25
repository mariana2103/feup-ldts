package pt.up.fe.blindfolded.viewer.element;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.game.elements.NPC;

public class NPCViewer implements ElementViewer<NPC> {
    @Override
    public void draw(NPC npc, LanternaGUI gui) {
        gui.drawNPC(npc.getPosition());
    }
}