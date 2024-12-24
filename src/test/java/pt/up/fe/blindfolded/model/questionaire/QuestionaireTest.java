package pt.up.fe.blindfolded.model.questionaire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class QuestionaireTest {

    private Questionaire questionaire;

    @BeforeEach
    void setUp() {
        questionaire = new Questionaire();
        Questionaire.resetlives();
    }

    @Test
    void testDecreaselives() {
        // Test that lives decrease correctly
        int initialLives = Questionaire.getlives();
        Questionaire.decreaselives();
        assertEquals(initialLives - 1, Questionaire.getlives());
    }

    @Test
    void testNolives() {
        // Test that nolives() returns true when lives are 0
        for (int i = 0; i < 3; i++) {
            Questionaire.decreaselives();
        }
        assertTrue(Questionaire.nolives());
    }

    @Test
    void testGetCurrentquestion() {
        // Test that current question is incremented correctly on instantiation
        int initialQuestion = Questionaire.getCurrentquestion();
        Questionaire questionaire2 = new Questionaire(); // This should increment currentquestion
        assertEquals(initialQuestion + 1, Questionaire.getCurrentquestion());
    }

    @Test
    void testResetCurrentquestion() {
        // Test that resetCurrentquestion sets currentquestion back to 0
        Questionaire.resetCurrentquestion();
        assertEquals(0, Questionaire.getCurrentquestion());
    }

    @Test
    void testResetlives() {
        // Test that resetlives sets lives back to 3
        Questionaire.decreaselives();
        Questionaire.resetlives();
        assertEquals(3, Questionaire.getlives());
    }

    @Test
    void testIsfinished() {
        // Test that isfinished returns true when currentquestion >= 10
        for (int i = 0; i < 10; i++) {
            new Questionaire(); // Increment currentquestion
        }
        assertTrue(Questionaire.isfinished());
    }

    @Test
    void testNextAnswer() {
        // Test that nextAnswer cycles through answers correctly
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        questionaire.nextAnswer();
        assertEquals("Answer2", questionaire.getAnswer(1));
        questionaire.nextAnswer();
        assertEquals("Answer3", questionaire.getAnswer(2));
        questionaire.nextAnswer(); // Should cycle back to Answer1
        assertEquals("Answer1", questionaire.getAnswer(0));
    }

    @Test
    void testPreviousAnswer() {
        // Test that previousAnswer cycles backward through answers correctly
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        questionaire.previousAnswer();
        assertEquals("Answer3", questionaire.getAnswer(2));
        questionaire.previousAnswer();
        assertEquals("Answer2", questionaire.getAnswer(1));
        questionaire.previousAnswer(); // Should cycle back to Answer1
        assertEquals("Answer1", questionaire.getAnswer(0));
    }

    @Test
    void testIsSelected() {
        // Test that isSelected correctly identifies the current selected answer
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        questionaire.nextAnswer();
        assertTrue(questionaire.isSelected(1)); // Second answer selected
        assertFalse(questionaire.isSelected(0)); // First answer not selected
    }

    @Test
    void testSetCorrect() {
        // Test setting the correct answer index
        questionaire.setCorrect(2);
        assertEquals(2, questionaire.getCorrect());
    }

    @Test
    void testIsCorrect() {
        // Test that isCorrect returns true when the selected answer matches the correct answer
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        questionaire.setCorrect(3); // Set the correct answer to Answer3

        // Select the first answer (Answer1)
        questionaire.nextAnswer(); // Current answer should now be "Answer2"
        assertFalse(questionaire.isCorrect()); // This should return false, since "Answer2" is not correct

        // Select the second answer (Answer3)
        questionaire.nextAnswer(); // Current answer should now be "Answer3"
        assertTrue(questionaire.isCorrect()); // This should return true, as "Answer3" is correct
    }


    @Test
    void testSetQuestion() {
        // Test setting the question string
        questionaire.setQuestion("What is 2+2?/4/5");
        assertEquals("What is 2+2?", questionaire.getQuestion().get(0));
        assertEquals("4", questionaire.getQuestion().get(1));
        assertEquals("5", questionaire.getQuestion().get(2));
    }

    @Test
    void testGetAnswers() {
        // Test getting the list of answers
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        assertEquals(3, questionaire.getAnswers().size());
        assertEquals("Answer1", questionaire.getAnswer(0));
        assertEquals("Answer2", questionaire.getAnswer(1));
        assertEquals("Answer3", questionaire.getAnswer(2));
    }

    @Test
    void testGetAnswer() {
        // Test getting a specific answer by index
        questionaire.setAnswers(Arrays.asList("Answer1", "Answer2", "Answer3"));
        assertEquals("Answer2", questionaire.getAnswer(1));
    }
}
