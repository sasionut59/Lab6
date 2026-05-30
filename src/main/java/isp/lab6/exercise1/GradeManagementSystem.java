package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.List;

public class GradeManagementSystem {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addStudentGrade(String studentId, String subject, int grade) {
        Student student = findStudentById(studentId);
        if (student != null) {
            student.addGrade(subject, grade);
        }
    }

    public void removeStudent(String studentId) {
        students.removeIf(student -> student.getId().equals(studentId));
    }

    public void updateStudentName(String studentId, String newName) {
        Student student = findStudentById(studentId);
        if (student != null) {
            student.setName(newName);
        }
    }

    public double calculateAverageGrade(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return 0;
        }
        return student.calculateAverage();
    }

    public void displayStudents() {
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }
}