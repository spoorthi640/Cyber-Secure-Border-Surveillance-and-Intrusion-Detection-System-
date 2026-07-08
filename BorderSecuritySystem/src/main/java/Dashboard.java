/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */

import javax.swing.*;
import java.sql.*;

public class Dashboard extends JFrame {

    JLabel totalAlerts, highAlerts, resolvedAlerts, totalOfficers;

    String role; // 🔐 store role

    public Dashboard(String role) {
        this.role = role;

        setTitle("Dashboard (" + role + ")");
        setSize(550, 450);
        setLayout(null);

        JLabel title = new JLabel("Border Surveillance Dashboard");
        title.setBounds(120, 20, 300, 30);
        add(title);

        // 🔥 STATS LABELS
        totalAlerts = new JLabel("Total Alerts: ");
        totalAlerts.setBounds(50, 60, 200, 25);
        add(totalAlerts);

        highAlerts = new JLabel("High Alerts: ");
        highAlerts.setBounds(50, 80, 200, 25);
        add(highAlerts);

        resolvedAlerts = new JLabel("Resolved Alerts: ");
        resolvedAlerts.setBounds(50, 100, 200, 25);
        add(resolvedAlerts);

        totalOfficers = new JLabel("Total Officers: ");
        totalOfficers.setBounds(50, 120, 200, 25);
        add(totalOfficers);

        // 🔘 BUTTONS
        JButton alertsBtn = new JButton("View Alerts");
        alertsBtn.setBounds(150, 150, 150, 40);
        add(alertsBtn);
        alertsBtn.addActionListener(e -> new AlertsPage());

        JButton sensorsBtn = new JButton("View Sensors");
        sensorsBtn.setBounds(150, 200, 150, 40);
        add(sensorsBtn);
        sensorsBtn.addActionListener(e -> new SensorsPage());

        JButton assignBtn = new JButton("Assign Officer");
        assignBtn.setBounds(150, 250, 150, 40);
        add(assignBtn);
        assignBtn.addActionListener(e -> new AssignOfficerPage());

        JButton updateBtn = new JButton("Update Status");
        updateBtn.setBounds(150, 300, 150, 40);
        add(updateBtn);
        updateBtn.addActionListener(e -> new UpdateStatusPage());

        JButton viewAssignBtn = new JButton("View Assignments");
        viewAssignBtn.setBounds(320, 150, 150, 40);
        add(viewAssignBtn);
        viewAssignBtn.addActionListener(e -> new ViewAssignmentsPage());

        JButton readingsBtn = new JButton("Sensor Readings");
        readingsBtn.setBounds(320, 200, 150, 40);
        add(readingsBtn);
        readingsBtn.addActionListener(e -> new SensorReadingsPage());

        JButton zoneBtn = new JButton("Zone Monitor");
        zoneBtn.setBounds(320, 250, 150, 40);
        add(zoneBtn);
        zoneBtn.addActionListener(e -> new ZoneMonitoringPage());

        JButton reportBtn = new JButton("Reports");
        reportBtn.setBounds(320, 300, 150, 40);
        add(reportBtn);
        reportBtn.addActionListener(e -> new ReportsPage());

        JButton searchBtn = new JButton("Search Alerts");
        searchBtn.setBounds(150, 350, 150, 40);
        add(searchBtn);
        searchBtn.addActionListener(e -> new SearchAlertsPage());

        // 🔐 ROLE-BASED ACCESS CONTROL

        if (role.equalsIgnoreCase("Officer")) {
            assignBtn.setEnabled(false); // cannot assign
        }

        if (role.equalsIgnoreCase("Commander")) {
            assignBtn.setEnabled(false);
            updateBtn.setEnabled(false); // cannot update
        }

        // Admin → full access (no restriction)

        // 🔥 LOAD STATS
        loadStats();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 📊 METHOD TO LOAD STATS
    public void loadStats() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            Statement st = con.createStatement();

            ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM Intrusion_Alert");
            if (rs1.next()) {
                totalAlerts.setText("Total Alerts: " + rs1.getInt(1));
            }

            ResultSet rs2 = st.executeQuery("SELECT COUNT(*) FROM Intrusion_Alert WHERE alert_level='High'");
            if (rs2.next()) {
                highAlerts.setText("High Alerts: " + rs2.getInt(1));
            }

            ResultSet rs3 = st.executeQuery("SELECT COUNT(*) FROM Intrusion_Alert WHERE status='Resolved'");
            if (rs3.next()) {
                resolvedAlerts.setText("Resolved Alerts: " + rs3.getInt(1));
            }

            ResultSet rs4 = st.executeQuery("SELECT COUNT(*) FROM Officer");
            if (rs4.next()) {
                totalOfficers.setText("Total Officers: " + rs4.getInt(1));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Dashboard("admin");
    }
}