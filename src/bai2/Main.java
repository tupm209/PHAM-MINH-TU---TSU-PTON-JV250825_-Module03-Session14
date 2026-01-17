package bai2;

import bai1.java.Student;
import bai1.java.StudentManager;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager();
        Student student = new Student(1, "Nguyễn Văn A", 21);
        studentManager.updateStudent(student);
    }
}
