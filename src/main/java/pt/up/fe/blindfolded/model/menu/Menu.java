package pt.up.fe.blindfolded.model.menu;

import java.util.List;

public class Menu {
    private final List<String> entries;
    private final String text;
    private int currentEntry = 0;

    public Menu(String text, List<String> entries) {
        this.entries = entries;
        this.text= text;
    }

    public void nextEntry() {
        currentEntry++;
        if (currentEntry > this.entries.size() - 1)
            currentEntry = 0;
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0)
            currentEntry = this.entries.size() - 1;
    }

    public String getEntry(int i) {
        return entries.get(i);
    }

    public String getText() {
        return this.text;
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public boolean isSelectedExit() {
        return isSelected(getNumberEntries() - 1);
    }

    public boolean isSelectedControl() {
        return isSelected(1);
    }

    public boolean isSelectedStart() {
        return isSelected(0);
    }

    public int getNumberEntries() {
        return this.entries.size();
    }

    public boolean isLogo() {
        return !(text.equals("YOU LOST") || text.equals("YOU WON"));
    }


}
