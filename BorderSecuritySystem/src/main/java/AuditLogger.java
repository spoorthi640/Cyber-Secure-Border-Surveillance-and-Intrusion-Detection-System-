/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */
import java.sql.*;
import java.net.InetAddress;

public class AuditLogger {

    public static void log(int userId, String action) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String ip = InetAddress.getLocalHost().getHostAddress();

            String query = "INSERT INTO Audit_Log (user_id, action_performed, action_time, ip_address) VALUES (?, ?, NOW(), ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, userId);
            pst.setString(2, action);
            pst.setString(3, ip);

            pst.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}