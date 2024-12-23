package pt.up.fe.blindfolded.model.questionaire;

import java.util.ArrayList;
import java.util.List;

public class Questionaire {
    private static int lives = 3;
    private List<String> question;
    private List<String> answers;
    private int currentAnswer = 0;
    private static int currentquestion = 0;
    private int correctAnswer;

    public Questionaire() {
        currentquestion++;
    }

    public static void decreaselives() {
        lives--;
    }

    public static boolean nolives() {
        return lives == 0;
    }

    public static int getCurrentquestion() {
        return currentquestion;
    }

    public static int getlives() {
        return lives;
    }

    public static void resetCurrentquestion() {
        currentquestion = 0;
    }

    public static void resetlives() {
        lives = 3;
    }

    public static boolean isfinished() {
        return (currentquestion >= 10);
    }

    public void nextAnswer() {
        currentAnswer++;
        if (currentAnswer > this.answers.size() - 1)
            currentAnswer = 0;
    }

    public void previousAnswer() {
        currentAnswer--;
        if (currentAnswer < 0)
            currentAnswer = this.answers.size() - 1;
    }

    public List<String> getAnswers(){
        return this.answers;
    }

    public void setCorrect(int i){
        this.correctAnswer = i;
    }

    public int getCorrect(){
        return this.correctAnswer;
    }

    public List<String> getQuestion() {
        return this.question;
    }

    public void setQuestion(String line) {

        this.question = List.of(line.split("/"));
    }

    public String getAnswer(int i) {
        return answers.get(i);
    }

    public boolean isSelected(int i) {
        return currentAnswer == i;
    }

    public int getNumberAnswers() {
        return this.answers.size();
    }

    public boolean isCorrect(){
        return isSelected(getCorrect()-1);
    }

    public void setAnswers(List<String> answers) {
        this.answers = new ArrayList<>();
        for (String answer : answers) {
            this.answers.addAll(List.of(answer.split("/")));
        }
    }
}
