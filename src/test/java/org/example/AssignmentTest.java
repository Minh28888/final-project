package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    /**
     * Checks if an assignment score is valid
     * @param assignment the score of the assignment
     * @return true if it is valid, false otherwise
     */
    private boolean areAllScoresValid(Assignment assignment) {
        for (Integer score : assignment.getScores()) {
            if (score == null || score < 0 || score > 100) {
                return false;
            }
        }
        return true;
    }
    @Test
    void testCalcAssignmentAvg_noScores() {
        Assignment input = new Assignment("Quiz 1", 20);
        double expected = 0;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_twoScores() {
        Assignment input = new Assignment("Quiz 1", 20);
        input.getScores().add(80);
        input.getScores().add(90);
        double expected = 85;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_nullIgnored() {
        Assignment input = new Assignment("Quiz 1", 20);
        input.getScores().add(80);
        input.getScores().add(null);
        input.getScores().add(100);
        double expected = 90;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_onlyNull() {
        Assignment input = new Assignment("Quiz 1", 20);
        input.getScores().add(null);
        double expected = 0;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_range() {
        Assignment input = new Assignment("Quiz 1", 20);
        for (int i = 0; i < 500; i++) {
            input.getScores().add(null);
        }
        boolean expected = true;
        input.generateRandomScore();
        boolean result = areAllScoresValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_noStudent() {
        Assignment input = new Assignment("Quiz 1", 20);
        int expected = 0;
        input.generateRandomScore();
        int result = input.getScores().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_differentIds() {
        Assignment input = new Assignment("Quiz 1", 10);
        boolean expected = false;
        Assignment other = new Assignment("Quiz 2", 10);
        boolean result = input.getAssignmentId().equals(other.getAssignmentId());

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_id() {
        Assignment input = new Assignment("Quiz 1", 20);
        boolean expected = true;
        boolean result = input.toString().contains(input.getAssignmentId());

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_name() {
        Assignment input = new Assignment("Quiz 1", 20);
        boolean expected = true;
        boolean result = input.toString().contains("Quiz 1");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_weight() {
        Assignment input = new Assignment("Quiz 1", 20);
        boolean expected = true;
        boolean result = input.toString().contains("20.0");

        Assertions.assertEquals(expected, result);
    }
}
