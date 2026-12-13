package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void testRegisterCourse_success() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        Course course =
                new Course("Programming 1",
                        3.0,
                        dept);

        boolean expected = true;

        boolean result = input.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_duplicateCourse() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        Course course =
                new Course("Programming 1",
                        3.0,
                        dept);

        input.registerCourse(course);

        boolean expected = false;

        boolean result = input.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_success() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        Course course =
                new Course("Programming 1",
                        3.0,
                        dept);

        input.registerCourse(course);

        boolean expected = true;

        boolean result = input.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_notRegistered() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        Course course =
                new Course("Programming 1",
                        3.0,
                        dept);

        boolean expected = false;

        boolean result = input.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_notNull() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        String result = input.toSimplifiedString();

        Assertions.assertNotNull(result);
    }

    @Test
    void testToString_notNull() {

        Department dept = new Department("Computer Science");

        Address address =
                new Address(1, "Main Street",
                        "Montreal",
                        Province.QC,
                        "A1B2C3");

        Student input =
                new Student("John Smith",
                        Gender.MALE,
                        address,
                        dept);

        String result = input.toString();

        Assertions.assertNotNull(result);
    }
}
