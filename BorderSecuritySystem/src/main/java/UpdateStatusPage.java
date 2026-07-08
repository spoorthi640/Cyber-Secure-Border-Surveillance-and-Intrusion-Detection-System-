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

public class UpdateStatusPage extends JFrame {

    JTextField alertField;
    JComboBox<String> statusBox;

    public UpdateStatusPage() {
        setTitle("Update Alert Status");
        setSize(400, 300);
        setLayout(null);

        JLabel l1 = new JLabel("Alert ID:");
        l1.setBounds(50, 50, 100, 30);
        add(l1);

        alertField = new JTextField();
        alertField.setBounds(150, 50, 150, 30);
        add(alertField);

        JLabel l2 = new JLabel("Status:");
        l2.setBounds(50, 100, 100, 30);
        add(l2);

        String[] statuses = {"Open", "Investigating", "Resolved"};
        statusBox = new JComboBox<>(statuses);
        statusBox.setBounds(150, 100, 150, 30);
        add(statusBox);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(120, 170, 120, 40);
        add(updateBtn);

        updateBtn.addActionListener(e -> updateStatus());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void updateStatus() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "UPDATE Intrusion_Alert SET status=? WHERE alert_id=?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, statusBox.getSelectedItem().toString());
            pst.setInt(2, Integer.parseInt(alertField.getText()));

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Status Updated!");
                AuditLogger.log(1, "Updated alert status");
            } else {
                JOptionPane.showMessageDialog(this, "Alert ID not found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}