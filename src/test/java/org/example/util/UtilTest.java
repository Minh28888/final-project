package org.example.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void testToTitleCase_mixedCase() {
        String input = "yi wANg";
        String expected = "Yi Wang";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_severalWords() {
        String input = "computer SCIENCE and mATH";
        String expected = "Computer Science And Math";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_oneWord() {
        String input = "hELLO";
        String expected = "Hello";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_alreadyTitleCase() {
        String input = "Yi Wang";
        String expected = "Yi Wang";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_oneLetterWords() {
        String input = "a b c";
        String expected = "A B C";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_emptyString() {
        String input = "";
        String expected = "";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToTitleCase_null() {
        String input = null;
        String expected = null;
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expected, result);
    }
}
