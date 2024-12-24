package pt.up.fe.blindfolded.viewer.lore;

import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class InfoViewer<T extends Info> extends StateViewer<T> {
    private final EntryViewer entryViewer;
    public InfoViewer(T info, ViewerManager viewerManager) {
        super(info);
        loadLore("src/main/resources/text/lore2.txt");
        this.entryViewer = viewerManager.getEntryViewer();

    }

    public void loadLore(String filePath) {
        StringBuilder lore = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lore.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        getModel().setLore(lore.toString().trim());
    }

    @Override
    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawBackgroundAndFrame(gui, StateViewer.FRAME_COLOR, StateViewer.BACKGROUND_COLOR,5,5);
        // Draw the lore text starting at position (0, 0) to fill the whole page
        String[] lines = getModel().getLore().split("\n");
        for (int i = 0; i < lines.length; i++) {
            entryViewer.draw(
                    new Position(10, 10 + (i*15)),
                    lines[i],
                    StateViewer.NOT_SELECTED_COLOR,
                    gui,
                    1);

        }
        gui.refresh();
    }
}