package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class CourseTest {
    @Test
    void testAddAssignment() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        boolean expected = true;
        boolean result = input.addAssignment("Quiz 1", 20);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testAddAssignment_assignmentAdded() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        input.addAssignment("Quiz 1", 20);

        int expected = 1;
        int result = input.getAssignments().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_true() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        input.addAssignment("Quiz 1", 20);
        input.addAssignment("Quiz 2", 30);
        input.addAssignment("Final", 50);

        boolean expected = true;
        boolean result = input.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_false() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        input.addAssignment("Quiz 1", 20);
        input.addAssignment("Quiz 2", 30);

        boolean expected = false;
        boolean result = input.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_success() {

        Department dept = new Department("Computer Science");

        Course course = new Course("Programming 1", 3.0, dept);

        Address address = new Address(
                1,
                "Main Street",
                "Montreal",
                Province.QC,
                "A1B2C3"
        );

        Student student = new Student(
                "John Smith",
                Gender.MALE,
                address,
                dept
        );

        boolean expected = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_studentAdded() {

        Department dept = new Department("Computer Science");

        Course course = new Course("Programming 1", 3.0, dept);

        Address address = new Address(
                1,
                "Main Street",
                "Montreal",
                Province.QC,
                "A1B2C3"
        );

        Student student = new Student(
                "John Smith",
                Gender.MALE,
                address,
                dept
        );

        course.registerStudent(student);

        int expected = 1;
        int result = course.getRegisteredStudents().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_notNull() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        String result = input.toSimplifiedString();

        Assertions.assertNotNull(result);
    }

    @Test
    void testToString_notNull() {

        Department dept = new Department("Computer Science");
        Course input = new Course("Programming 1", 3.0, dept);

        String result = input.toString();

        Assertions.assertNotNull(result);
    }
}
