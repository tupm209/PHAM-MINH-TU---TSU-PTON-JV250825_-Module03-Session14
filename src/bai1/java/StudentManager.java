package bai1.java;

import Database.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StudentManager {
    public void addStudents(List<Student> students) {
        Connection conn = null;
        try {
            conn = ConnectionDB.openConnection();
            if (conn != null){
                conn.setAutoCommit(false);
                for (Student student : students){
                    CallableStatement call = conn.prepareCall("{call add_student(?,?)}");
                    call.setString(1, student.getName());
                    call.setInt(2, student.getAge());
                    call.executeUpdate();
                }
                conn.commit();
                System.out.println("Đã thêm sinh viên thành công");
            }
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException rollbackEx){
                rollbackEx.printStackTrace();
            }
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void updateStudent(Student student) {
        Connection conn = null;
        try {
            conn = ConnectionDB.openConnection();
            if (conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call update_student(?,?,?)}");
                call.setInt(1, student.getId());
                call.setString(2, student.getName());
                call.setInt(3, student.getAge());
                call.executeUpdate();
                conn.commit();
                System.out.println("Đã cập nhật thành công");
            }
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException rollbackEx){
                rollbackEx.printStackTrace();
            }
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    public void deleteStudentByAge(int age){
        Connection conn = null;
        try {
            conn = ConnectionDB.openConnection();
            if (conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call delete_students_by_age(?)}");
                call.setInt(1, age);
                int count = call.executeUpdate();
                if(count > 0){
                    conn.commit();
                    System.out.println("Đã xóa thành công " + count + " học sinh tuổi nhỏ hơn: " + age);
                }else{
                    System.out.println("Không tìm thấy học sinh nào có tuổi nhỏ hơn: " + age);
                }

            }
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.out.println("Đã xảy ra lỗi");
            }catch (SQLException rollbackEx){
                rollbackEx.printStackTrace();
            }
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}


