package pt.up.fe.blindfolded.viewer.questionaire;


import pt.up.fe.blindfolded.gui.GUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.viewer.StateViewer;
import pt.up.fe.blindfolded.viewer.ViewerManager;
import pt.up.fe.blindfolded.viewer.menu.EntryViewer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuestionaireViewer<T extends Questionaire> extends StateViewer<T> {
    private final EntryViewer entryViewer;

    public QuestionaireViewer(T questionaire, ViewerManager viewerManager) throws IOException {
        super(questionaire);
        this.entryViewer = viewerManager.getEntryViewer();
        loadQuestionFromFile("src/main/resources/text/questions.txt");
    }

    public void loadQuestionFromFile(String filePath) throws IOException {
        int startLine = (Questionaire.getCurrentquestion() - 1) * 6; // Adjusted for 6 lines per question
        List<String> answers = new ArrayList<>(4);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int currentLine = 0;

            // Navigate to the starting line of the question
            while ((line = reader.readLine()) != null) {
                if (currentLine == startLine) {
                    // Save the question
                    getModel().setQuestion(line);

                    // Read 4 lines for answers
                    for (int i = 0; i < 4; i++) {
                        line = reader.readLine();
                        currentLine++;
                        if (line == null) {
                            throw new IOException("File does not contain enough lines for the answers.");
                        }
                        answers.add(line);
                    }
                    getModel().setAnswers(answers);

                    // Read the correct answer index
                    line = reader.readLine();
                    currentLine++;
                    if (line == null) {
                        throw new IOException("File does not contain the correct answer line.");
                    }
                    try {
                        int correctIndex = Integer.parseInt(line.trim());
                        getModel().setCorrect(correctIndex);
                    } catch (NumberFormatException e) {
                        throw new IOException("Invalid format for correct answer index at line " + currentLine, e);
                    }
                    return;
                }
                currentLine++;
            }

            // If we exit the loop without finding the question
            throw new IOException("Question number " + Questionaire.getCurrentquestion() + " not found in the file.");
        }
    }

    @Override
    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawBackgroundAndFrame(gui, StateViewer.frameColor, StateViewer.backgroundColor);
        entryViewer.draw(new Position(5, 30), getModel().getQuestion(), StateViewer.notSelectedColor, gui,2);
        for (int i = 0; i < getModel().getNumberAnswers(); i++)
            entryViewer.draw(
                    new Position(20, 60 + (i * 30)),
                    getModel().getAnswer(i),
                    getModel().isSelected(i) ? StateViewer.selectedColor : StateViewer.notSelectedColor,
                    gui,
                    2);
        entryViewer.draw(new Position(100, 180), "♥", StateViewer.Red, gui,2);
        gui.refresh();
    }
}