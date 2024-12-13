package pt.up.fe.blindfolded.viewer.lore;

import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.lore.Info;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.viewer.Viewer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class InfoViewer extends Viewer<Info> {

    public InfoViewer(Info info) {
        super(info);
        loadLore("src/main/resources/text/lore.txt");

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
    public void drawElements(LanternaGUI lanternaGUI) {

        lanternaGUI.paintBackground("#eef5ed");
        // Draw the lore text starting at position (0, 0) to fill the whole page
        String[] lines = getModel().getLore().split("\n");
        for (int i = 0; i < lines.length; i++) {
            lanternaGUI.drawText(new Position(0, i), lines[i], "#6a9176" ,"#eef5ed");
        }
    }
}