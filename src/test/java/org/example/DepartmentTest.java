package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testIsDepartmentNameValid_lettersAndSpace() {
        String input = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_oneWord() {
        String input = "math";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_digit() {
        String input = "Math2";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_symbol() {
        String input = "Comp-Sci";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_emptyString() {
        String input = "";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsDepartmentNameValid_null() {
        String input = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_titleCaseName() {
        String input = "computer SCIENCE";
        String expected = "Computer Science";
        Department department = new Department(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_idStartsWithD() {
        String input = "Computer Science";
        boolean expected = true;
        Department department = new Department(input);
        boolean result = department.getDepartmentId().startsWith("D");

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_idLength() {
        String input = "Computer Science";
        int expected = 3;
        Department department = new Department(input);
        int result = department.getDepartmentId().length();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_idsIncrease() {
        Department input = new Department("Math");
        int expected = Integer.parseInt(input.getDepartmentId().substring(1)) + 1;
        Department next = new Department("Physics");
        int result = Integer.parseInt(next.getDepartmentId().substring(1));

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_invalidNameId() {
        String input = "Math 101";
        String expected = null;
        Department department = new Department(input);
        String result = department.getDepartmentId();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_invalidNameName() {
        String input = "Math 101";
        String expected = null;
        Department department = new Department(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_invalidNameKeepsNextId() {
        Department input = new Department("Biology");
        int expected = Integer.parseInt(input.getDepartmentId().substring(1)) + 1;
        new Department("Bad Name 1");
        Department next = new Department("Chemistry");
        int result = Integer.parseInt(next.getDepartmentId().substring(1));

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_valid() {
        String input = "applied MATH";
        String expected = "Applied Math";
        Department department = new Department("Math");
        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetDepartmentName_invalid() {
        String input = "M4th";
        String expected = "Math";
        Department department = new Department("Math");
        department.setDepartmentName(input);
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }
}
