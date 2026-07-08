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

public class SearchAlertsPage extends JFrame {

    JTextField searchField;
    JTable table;
    DefaultTableModel model;

    public SearchAlertsPage() {
        setTitle("Search Alerts");
        setSize(600, 400);
        setLayout(null);

        JLabel label = new JLabel("Enter Level/Status:");
        label.setBounds(50, 20, 150, 30);
        add(label);

        searchField = new JTextField();
        searchField.setBounds(200, 20, 150, 30);
        add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(380, 20, 100, 30);
        add(searchBtn);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Alert ID");
        model.addColumn("Zone ID");
        model.addColumn("Level");
        model.addColumn("Status");
        model.addColumn("Time");

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 80, 500, 250);
        add(pane);

        searchBtn.addActionListener(e -> searchAlerts());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void searchAlerts() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String input = searchField.getText();

            String query = "SELECT * FROM Intrusion_Alert WHERE alert_level=? OR status=?";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, input);
            pst.setString(2, input);

            ResultSet rs = pst.executeQuery();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("alert_id"),
                    rs.getInt("zone_id"),
                    rs.getString("alert_level"),
                    rs.getString("status"),
                    rs.getString("alert_time")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
