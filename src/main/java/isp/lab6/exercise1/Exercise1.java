package isp.lab6.exercise1;

public class Exercise1 {
    public static void main(String[] args) {
        GradeManagementSystem system = new GradeManagementSystem();

        Student student = new Student("1", "Ionut");
        system.addStudent(student);

        system.addStudentGrade("1", "Math", 9);
        system.addStudentGrade("1", "English", 10);

        system.updateStudentName("1", "Ionut Sas");

        system.displayStudents();

        System.out.println("Average: " + system.calculateAverageGrade("1"));

        system.removeStudent("1");
        system.displayStudents();
    }
}