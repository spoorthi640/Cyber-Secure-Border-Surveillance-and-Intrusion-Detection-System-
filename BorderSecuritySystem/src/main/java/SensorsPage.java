/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class SensorsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public SensorsPage() {
        setTitle("Sensors");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Sensor ID");
        model.addColumn("Type");
        model.addColumn("Installation Date");
        model.addColumn("Status");
        model.addColumn("Zone ID");

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 50, 500, 250);
        add(pane);

        loadSensors();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadSensors() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "SELECT * FROM Sensor WHERE status='Active'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("sensor_id"),
                    rs.getString("sensor_type"),
                    rs.getString("installation_date"),
                    rs.getString("status"),
                    rs.getInt("zone_id")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
