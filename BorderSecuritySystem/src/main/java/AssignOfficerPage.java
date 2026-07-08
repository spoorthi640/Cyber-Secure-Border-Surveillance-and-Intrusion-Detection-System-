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

public class AssignOfficerPage extends JFrame {

    JTextField alertField, officerField;

    public AssignOfficerPage() {
        setTitle("Assign Officer");
        setSize(400, 300);
        setLayout(null);

        JLabel l1 = new JLabel("Alert ID:");
        l1.setBounds(50, 50, 100, 30);
        add(l1);

        alertField = new JTextField();
        alertField.setBounds(150, 50, 150, 30);
        add(alertField);

        JLabel l2 = new JLabel("Officer ID:");
        l2.setBounds(50, 100, 100, 30);
        add(l2);

        officerField = new JTextField();
        officerField.setBounds(150, 100, 150, 30);
        add(officerField);

        JButton assignBtn = new JButton("Assign");
        assignBtn.setBounds(120, 160, 120, 40);
        add(assignBtn);

        assignBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignOfficer();
            }
        });
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void assignOfficer() {
        System.out.println("Assign button clicked");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "INSERT INTO Alert_Assignment (alert_id, officer_id, assigned_time, response_status) VALUES (?, ?, NOW(), 'Assigned')";
            AuditLogger.log(1, "Assigned officer to alert");
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(alertField.getText()));
            pst.setInt(2, Integer.parseInt(officerField.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Officer Assigned!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}