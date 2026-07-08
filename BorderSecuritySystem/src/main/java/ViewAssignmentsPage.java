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

public class ViewAssignmentsPage extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewAssignmentsPage() {
        setTitle("Alert Assignments");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Alert ID");
        model.addColumn("Officer Name");
        model.addColumn("Status");
        model.addColumn("Assigned Time");

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 50, 500, 250);
        add(pane);

        loadAssignments();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadAssignments() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "SELECT a.alert_id, o.officer_name, a.response_status, a.assigned_time " +
                           "FROM Alert_Assignment a JOIN Officer o ON a.officer_id = o.officer_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("alert_id"),
                    rs.getString("officer_name"),
                    rs.getString("response_status"),
                    rs.getString("assigned_time")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}