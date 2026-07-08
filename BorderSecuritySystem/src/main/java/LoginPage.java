/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn;

    public LoginPage() {
        setTitle("Login");
        setSize(300, 200);
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 80, 25);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(120, 30, 120, 25);
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 70, 120, 25);
        add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 110, 80, 30);
        add(loginBtn);

        // Button Action
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔐 Login Logic with Role-Based Access
    public void login() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "SELECT * FROM System_User WHERE username=? AND password_hash=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                // 🔥 GET ROLE FROM DATABASE
                String role = rs.getString("role");
                int userId = rs.getInt("user_id");

                JOptionPane.showMessageDialog(this,
                        "Login Successful (" + role + ")");

                // ✅ AUDIT LOG
                AuditLogger.log(userId, "User Logged In");

                System.out.println("Opening Dashboard...");

                // 🔥 PASS ROLE TO DASHBOARD
                new Dashboard(role);

                dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}