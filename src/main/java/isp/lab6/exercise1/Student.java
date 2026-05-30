package isp.lab6.exercise1;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String id;
    private String name;
    private Map<String, Integer> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addGrade(String subject, int grade) {
        grades.put(subject, grade);
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (int grade : grades.values()) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    @Override
    public String toString() {
        return id + " - " + name + " " + grades;
    }
}