package pt.up.fe.blindfolded.viewer.questionaire;


import pt.up.fe.blindfolded.gui.LanternaGUI;
import pt.up.fe.blindfolded.model.Position;
import pt.up.fe.blindfolded.model.questionaire.Questionaire;
import pt.up.fe.blindfolded.viewer.Viewer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuestionaireViewer extends Viewer<Questionaire> {
    public QuestionaireViewer(Questionaire questionaire) throws IOException {
        super(questionaire);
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
    public void drawElements(LanternaGUI lanternaGUI) {
        lanternaGUI.paintBackground("#eef5ed");
        lanternaGUI.drawText(new Position(5, 5), getModel().getQuestion() + getModel().getCorrect(), "#6a9176","#eef5ed");

        for (int i = 0; i < getModel().getNumberAnswers(); i++)
            lanternaGUI.drawText(
                    new Position(5, 7 + i),
                    getModel().getAnswer(i),
                    getModel().isSelected(i) ? "#6a9176" : "#94b39d","#eef5ed");

        lanternaGUI.drawText(new Position(5, 13), "♥".repeat(Questionaire.getlives()), "#631015","#eef5ed");

    }
}
