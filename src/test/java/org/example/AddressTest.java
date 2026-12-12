package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void testIsPostalCodeValid_normalCase() {
        String input = "A1B2C3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_lowerCase() {
        String input = "a1b2c3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_wrongFormat() {
        String input = "1A2B3C";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_tooShort() {
        String input = "A1B2C";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_tooLong() {
        String input = "A1B2C3D";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_onlyLetters() {
        String input = "ABCDEF";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_onlyDigits() {
        String input = "123456";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_null() {
        String input = null;
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_valid() {
        Address address = new Address(123, "aaa", "Mtl", Province.QC, "A1B2C3");

        Assertions.assertEquals(123, address.getStreetNo());
        Assertions.assertEquals("aaa", address.getStreet());
        Assertions.assertEquals("Mtl", address.getCity());
        Assertions.assertEquals(Province.QC, address.getProvince());
        Assertions.assertEquals("A1B2C3",address.getPostalCode());
    }

    @Test
    void testConstructor_invalid() {
        Address address = new Address(123, "aaa", "Mtl", Province.QC, "1a2b3c");

        Assertions.assertEquals(0, address.getStreetNo());
        Assertions.assertNull(address.getStreet());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
        Assertions.assertNull(address.getPostalCode());
    }

    @Test
    void testSetPostalCode_lowerCase() {
        Address address = new Address(123, "aaa", "Mtl", Province.QC, "a1b2c3");
        address.setPostalCode("d4e5f6");
        String expected = "D4E5F6";
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_invalid() {
        Address address = new Address(123, "aaa", "Mtl", Province.QC, "a1b2c3");
        address.setPostalCode("1a2b3c");
        String expected = "A1B2C3";
        String result = address.getPostalCode();

        Assertions.assertEquals(expected, result);
    }
}
