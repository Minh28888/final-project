package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.util.Util;

@Getter
@EqualsAndHashCode
@ToString
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;

    /**
     * Checks if a department name is valid
     *
     * @param departmentName the department name to check
     * @return true if the name is valid, false if it isn't
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.length() == 0) {
            return false;
        }

        String upper = departmentName.toUpperCase();
        for (int i = 0; i < upper.length(); i++) {
            char c = upper.charAt(i);
            if (c != ' ' && (c < 'A' || c > 'Z')) {
                return false;
            }
        }

        return true;
    }

    /**
     * Creates a department with an automatically generated id, if the name is invalid, everything is null
     *
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            this.departmentName = Util.toTitleCase(departmentName);
            nextId++;
        }
    }

    /**
     * Sets the department name, an invalid name is ignored
     *
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
