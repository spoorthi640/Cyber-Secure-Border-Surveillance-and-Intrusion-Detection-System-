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
import java.awt.*;
import java.sql.*;

public class ZoneMonitoringPage extends JFrame {

    JComboBox<String> zoneBox;
    JTable sensorTable, alertTable;
    DefaultTableModel sensorModel, alertModel;

    public ZoneMonitoringPage() {
        setTitle("Zone Monitoring");
        setSize(700, 500);
        setLayout(null);

        JLabel label = new JLabel("Select Zone:");
        label.setBounds(50, 20, 100, 25);
        add(label);

        zoneBox = new JComboBox<>(new String[]{
            "101","102","103","104","105","106","107"
        });
        zoneBox.setBounds(150, 20, 100, 25);
        add(zoneBox);

        JButton loadBtn = new JButton("Load Data");
        loadBtn.setBounds(270, 20, 120, 25);
        add(loadBtn);

        // Sensor Table
        sensorModel = new DefaultTableModel();
        sensorTable = new JTable(sensorModel);

        sensorModel.addColumn("Sensor ID");
        sensorModel.addColumn("Type");
        sensorModel.addColumn("Status");

        JScrollPane sPane = new JScrollPane(sensorTable);
        sPane.setBounds(50, 70, 600, 150);
        add(sPane);

        // Alert Table
        alertModel = new DefaultTableModel();
        alertTable = new JTable(alertModel);

        alertModel.addColumn("Alert ID");
        alertModel.addColumn("Level");
        alertModel.addColumn("Status");

        JScrollPane aPane = new JScrollPane(alertTable);
        aPane.setBounds(50, 250, 600, 150);
        add(aPane);

        loadBtn.addActionListener(e -> loadZoneData());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadZoneData() {
        try {
            String zone = zoneBox.getSelectedItem().toString();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            // Load Sensors
            sensorModel.setRowCount(0);
            String sensorQuery = "SELECT * FROM Sensor WHERE zone_id=?";
            PreparedStatement pst1 = con.prepareStatement(sensorQuery);
            pst1.setString(1, zone);
            ResultSet rs1 = pst1.executeQuery();

            while (rs1.next()) {
                sensorModel.addRow(new Object[]{
                    rs1.getInt("sensor_id"),
                    rs1.getString("sensor_type"),
                    rs1.getString("status")
                });
            }

            // Load Alerts
            alertModel.setRowCount(0);
            String alertQuery = "SELECT * FROM Intrusion_Alert WHERE zone_id=?";
            PreparedStatement pst2 = con.prepareStatement(alertQuery);
            pst2.setString(1, zone);
            ResultSet rs2 = pst2.executeQuery();

            while (rs2.next()) {
                alertModel.addRow(new Object[]{
                    rs2.getInt("alert_id"),
                    rs2.getString("alert_level"),
                    rs2.getString("status")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}