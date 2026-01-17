package bai1.java;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager();
        List<Student> students = Arrays.asList(
                new Student(0, "Nguyễn Văn A", 20),
                new Student(0, "Trần Thị B", 22),
                new Student(0, "Lê Văn C", 19)
        );

        studentManager.addStudents(students);
    }
}
