package bai3;

import bai1.java.StudentManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager studentManager = new StudentManager();
        System.out.println("Nhập tuổi để xóa những học sinh có độ tuổi nhỏ hơn: ");
        int inputAge = Integer.parseInt(sc.nextLine());
        studentManager.deleteStudentByAge(inputAge);
    }
}
