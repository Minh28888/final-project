package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Assignment {
    @EqualsAndHashCode.Include
    private String assignmentId;
    @Setter
    private String assignmentName;
    @Setter
    private double weight;
    @ToString.Exclude
    private List<Integer> scores;
    private static int nextId = 1;

    /**
     * Creates an assignment with an automatically generated id and no scores
     *
     * @param assignmentName the name of the assignment
     * @param weight         the weight of the assignment
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
        nextId++;
    }

    /**
     * Calculates the average score of the assignment
     *
     * @return the average score, or 0 if there is no score yet
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    /**
     * Generates a random score for every student of the assignment.
     * A random level in [0, 10] decides the range of the score:
     * 0 -> [0, 60), 1-2 -> [60, 70), 3-4 -> [70, 80), 5-8 -> [80, 90), 9-10 -> [90, 100]
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int level = random.nextInt(0, 11);
            int score = switch (level) {
                case 0 -> random.nextInt(0, 60);
                case 1, 2 -> random.nextInt(60, 70);
                case 3, 4 -> random.nextInt(70, 80);
                case 5, 6, 7, 8 -> random.nextInt(80, 90);
                default -> random.nextInt(90, 101);
            };
            scores.set(i, score);
        }
    }
}
