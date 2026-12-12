package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    /**
     * Checks if a postal code is valid
     *
     * @param postalCode the postal code
     * @return true if the postal code is valid, false if it isn't
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        String upper = postalCode.toUpperCase();
        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);
            if (i % 2 == 0) {

                if (c < 'A' || c > 'Z') {
                    return false;
                }
            } else {

                if (c < '0' || c > '9') {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Creates an address, if the postal code is invalid, every field is set to null (0 for streetNo)
     *
     * @param streetNo   the street number
     * @param street     the street name
     * @param city       the city
     * @param province   the province
     * @param postalCode the postal code
     */
    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        }

    }

    /**
     * Sets the postal code, an invalid postal code is ignored
     *
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
