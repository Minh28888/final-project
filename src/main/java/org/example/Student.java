package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Student {
    @EqualsAndHashCode.Include
    private String studentId;
    private String studentName;
    @Setter
    private Gender gender;
    @Setter
    private Address address;
    @Setter
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 1;

    /**
     * Creates a student with an automatically generated id (S + 6 digits) and no registered courses
     *
     * @param studentName the name of the student
     * @param gender      the gender of the student
     * @param address     the address of the student
     * @param department  the department of the student
     */
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
        nextId++;
    }

    /**
     * Sets the student name in title case
     *
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Registers a course: adds the course to this student and adds this student to the course
     * (with a null score for every assignment of the course)
     *
     * @param course the course to register
     * @return true if the course was registered, false if it was already registered
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.registerStudent(this);

        return true;
    }

    /**
     * Drops a course: removes the course from this student and removes this student from the course
     *
     * @param course the course to drop
     * @return true if the course was dropped, false if it was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.removeStudent(this);

        return true;
    }

    /**
     * Converts the student to a simple string
     *
     * @return the student id, name and department name
     */
    public String toSimplifiedString() {
        return studentId + " " + studentName + " " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String result = "Student: " + studentId + ", " + studentName + ", " + gender
                + ", address: " + address + ", department: " + department + "\n";

        result += "Registered courses:\n";
        for (Course course : registeredCourses) {
            result += "  " + course.getCourseId() + " " + course.getCourseName() + " "
                    + course.getDepartment().getDepartmentName() + "\n";
        }

        return result;
    }
}
