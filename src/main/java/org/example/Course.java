package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {
    @EqualsAndHashCode.Include
    private String courseId;
    private String courseName;
    @Setter
    private double credits;
    @Setter
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;      // the final score of each registered student (same order as registeredStudents)
    private static int nextId = 1;

    /**
     * Creates a course with an automatically generated id (C-departmentId-twoDigitCourseId)
     *
     * @param courseName the name of the course
     * @param credits    the credits of the course
     * @param department the department that offers the course
     */
    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
        nextId++;
    }

    /**
     * Sets the course name in title case
     *
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the sum of the weights of all assignments equals 100
     *
     * @return true if the sum of the weights is 100, false otherwise
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        // doubles are compared with a small threshold instead of ==
        return Math.abs(sum - 100) < 0.00001;
    }

    /**
     * Adds a student to the course (course side only, use Student.registerCourse() to register both sides).
     * A null score is added for every assignment and a null final score is added for the student.
     *
     * @param student the student to add
     * @return true if the student was added, false if the student is already in the course
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    /**
     * Removes a student from the course (course side only, use Student.dropCourse() to drop both sides).
     * The scores of the student are removed as well, so the lists stay aligned.
     *
     * @param student the student to remove
     * @return true if the student was removed, false if the student is not in the course
     */
    public boolean removeStudent(Student student) {
        int index = registeredStudents.indexOf(student);
        if (index == -1) {
            return false;
        }

        registeredStudents.remove(index);
        for (Assignment assignment : assignments) {
            assignment.getScores().remove(index);
        }
        finalScores.remove(index);

        return true;
    }

    /**
     * Calculates the weighted average (final score) of every student, a missing score counts as 0
     *
     * @return the final scores, in the same order as the registered students
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course, with an empty (null) score for every registered student
     *
     * @param assignmentName the name of the assignment
     * @param weight         the weight of the assignment
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random scores for every assignment and student, then calculates the final score of every student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays the scores of the course in a table, with the average of each assignment
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);

        // header
        System.out.printf("%-21s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");

        // one line per student
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-21s", "        " + registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%15s", formatScore(assignment.getScores().get(i)));
            }
            System.out.printf("%15s\n", formatScore(finalScores.get(i)));
        }

        // average line
        System.out.printf("%-21s", "        Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * Formats a score for the table
     *
     * @param score the score
     * @return the score as a string
     */
    private static String formatScore(Integer score) {
        if (score == null) {
            return "-";
        }
        return String.valueOf(score);
    }

    /**
     * Converts the course to a simple string
     *
     * @return the course id, name, credits and department name
     */
    public String toSimplifiedString() {
        return courseId + " " + courseName + " " + credits + " " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String result = "Course: " + courseId + ", " + courseName + ", credits: " + credits
                + ", department: " + department.getDepartmentName() + "\n";

        result += "Assignments:\n";
        for (Assignment assignment : assignments) {
            result += "  " + assignment + "\n";
        }

        result += "Students:\n";
        for (Student student : registeredStudents) {
            result += "  " + student.toSimplifiedString() + "\n";
        }

        result += "Assignment weights valid: " + isAssignmentWeightValid();
        return result;
    }
}
