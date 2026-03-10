package TP3;
import java.util.*;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class University {

    private Set<Student> students;

    private Set<Course> courses;

    private Map<Student, Map<Course, Double>> grades;

    public University() {
        students = new HashSet<>();
        courses = new HashSet<>();
        grades = new HashMap<>();
    }
    public void addStudent(Student s) {
        students.add(s);
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

}
