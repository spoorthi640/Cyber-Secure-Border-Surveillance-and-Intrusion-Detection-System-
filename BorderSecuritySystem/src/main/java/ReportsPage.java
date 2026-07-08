/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReportsPage extends JFrame {

    JLabel totalToday, highCount, mediumCount, lowCount;
    JLabel activeZone;


    public ReportsPage() {
        setTitle("Reports & Analytics");
        setSize(400, 300);
        setLayout(null);

        JLabel title = new JLabel("System Reports");
        title.setBounds(120, 20, 200, 30);
        add(title);

        totalToday = new JLabel("Total Alerts Today: ");
        totalToday.setBounds(50, 80, 300, 25);
        add(totalToday);

        highCount = new JLabel("High Alerts: ");
        highCount.setBounds(50, 110, 300, 25);
        add(highCount);

        mediumCount = new JLabel("Medium Alerts: ");
        mediumCount.setBounds(50, 140, 300, 25);
        add(mediumCount);

        lowCount = new JLabel("Low Alerts: ");
        lowCount.setBounds(50, 170, 300, 25);
        add(lowCount);
        
       
        activeZone = new JLabel("Most Active Zone: ");
        activeZone.setBounds(50, 200, 300, 25);
        add(activeZone);

        loadReport();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadReport() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            Statement st = con.createStatement();

            // Total alerts today
            ResultSet rs1 = st.executeQuery(
                "SELECT COUNT(*) FROM Intrusion_Alert WHERE DATE(alert_time) = CURDATE()");
            if (rs1.next()) {
                totalToday.setText("Total Alerts Today: " + rs1.getInt(1));
            }

            // High alerts
            ResultSet rs2 = st.executeQuery(
                "SELECT COUNT(*) FROM Intrusion_Alert WHERE alert_level='High'");
            if (rs2.next()) {
                highCount.setText("High Alerts: " + rs2.getInt(1));
            }

            // Medium alerts
            ResultSet rs3 = st.executeQuery(
                "SELECT COUNT(*) FROM Intrusion_Alert WHERE alert_level='Medium'");
            if (rs3.next()) {
                mediumCount.setText("Medium Alerts: " + rs3.getInt(1));
            }

            // Low alerts
            ResultSet rs4 = st.executeQuery(
                "SELECT COUNT(*) FROM Intrusion_Alert WHERE alert_level='Low'");
            if (rs4.next()) {
                lowCount.setText("Low Alerts: " + rs4.getInt(1));
            }

            ResultSet rs5 = st.executeQuery("SELECT zone_id, COUNT(*) as total FROM Intrusion_Alert GROUP BY zone_id ORDER BY total DESC LIMIT 1");

            if (rs5.next()) {
                activeZone.setText("Most Active Zone: " + rs5.getInt("zone_id"));
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}