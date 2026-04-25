package com.mycompany.studentgradingsystem;

import java.io.*;
import java.util.*;

public class GradeManager implements Serializable {

    private Map<String, Student> students = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Map<String, String>> grades = new HashMap<>(); // studentId -> (courseCode -> grade)

    public Map<String, Student> getStudents() { return students; }
    public Map<String, Course> getCourses() { return courses; }

    public boolean addStudent(String id, String name, String major) {
        if (students.containsKey(id)) return false;
        students.put(id, new Student(id, name, major));
        return true;
    }

    public boolean addCourse(String code, String name, int credits) {
        if (courses.containsKey(code)) return false;
        courses.put(code, new Course(code, name, credits));
        return true;
    }

    public boolean assignGrade(String studentId, String courseCode, String grade) {
        if (!students.containsKey(studentId) || !courses.containsKey(courseCode)) return false;
        grades.putIfAbsent(studentId, new HashMap<>());
        grades.get(studentId).put(courseCode, grade);
        return true;
    }

    public boolean isValidGrade(String grade) {
        return grade.matches("[ABCDF]");
    }

    public double calculateGPA(String studentId) {
        if (!grades.containsKey(studentId)) return 0.0;
        Map<String, String> studentGrades = grades.get(studentId);
        double totalPoints = 0;
        int totalCredits = 0;
        for (Map.Entry<String, String> entry : studentGrades.entrySet()) {
            String courseCode = entry.getKey();
            String grade = entry.getValue();
            Course course = courses.get(courseCode);
            if (course == null) continue;
            int credits = course.getCredits();
            double points = gradeToPoints(grade);
            totalPoints += points * credits;
            totalCredits += credits;
        }
        if (totalCredits == 0) return 0.0;
        return totalPoints / totalCredits;
    }

    private double gradeToPoints(String grade) {
        switch (grade) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }

    public String generateReportCard(String studentId) {
        Student student = students.get(studentId);
        if (student == null) return "Student not found.";

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Transcript for %s (%s)\nMajor: %s\n\n", student.getName(), student.getId(), student.getMajor()));
        sb.append(String.format("%-10s %-30s %-7s %-7s\n", "Course", "Course Name", "Credits", "Grade"));
        sb.append("-------------------------------------------------------------\n");

        Map<String, String> studentGrades = grades.getOrDefault(studentId, Collections.emptyMap());

        for (String courseCode : studentGrades.keySet()) {
            Course course = courses.get(courseCode);
            if (course == null) continue;
            String grade = studentGrades.get(courseCode);
            sb.append(String.format("%-10s %-30s %-7d %-7s\n", course.getCode(), course.getName(), course.getCredits(), grade));
        }
        double gpa = calculateGPA(studentId);
        sb.append("\n");
        sb.append(String.format("Total GPA: %.2f\n", gpa));
        return sb.toString();
    }

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(this);
        }
    }

    public void loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            GradeManager loaded = (GradeManager) in.readObject();
            this.students = loaded.students;
            this.courses = loaded.courses;
            this.grades = loaded.grades;
        }
    }
}
