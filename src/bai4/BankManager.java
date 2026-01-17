package bai4;

import Database.ConnectionDB;

import java.lang.reflect.Type;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class BankManager {
    public void transferFunds(int id_from, int id_to, double amount){
        Connection conn = null;
        try {
            conn = ConnectionDB.openConnection();
            if (conn != null){
                conn.setAutoCommit(false);
                CallableStatement call = conn.prepareCall("{call transfer_funds(?,?,?,?)}");
                call.setInt(1, id_from);
                call.setInt(2, id_to);
                call.setDouble(3, amount);
                call.registerOutParameter(4, Types.VARCHAR);
                call.executeUpdate();
                conn.commit();
                String rs = call.getString(4);
                System.out.println(rs);
            }
        } catch (SQLException e) {
            try {
                if(conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex){
                throw new RuntimeException(ex);
            }
            System.out.println("Chuyển tiền thất bại");
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }
}
