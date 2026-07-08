/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author spoor
 */
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class AlertsPage extends JFrame {

    JTable table;
    DefaultTableModel model;
    JComboBox<String> filterBox;

    public AlertsPage() {
        setTitle("Intrusion Alerts");
        setSize(600, 400);
        setLayout(new BorderLayout());

        // 🔽 FILTER DROPDOWN
        filterBox = new JComboBox<>(new String[]{
            "All", "Today", "Last 7 Days"
        });
        add(filterBox, BorderLayout.NORTH);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Alert ID");
        model.addColumn("Zone ID");
        model.addColumn("Level");
        model.addColumn("Status");
        model.addColumn("Time");

        // 🎨 COLOR RENDERER
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                String level = table.getValueAt(row, 2).toString();

                if (level.equalsIgnoreCase("High")) {
                    c.setBackground(Color.RED);
                } else if (level.equalsIgnoreCase("Medium")) {
                    c.setBackground(Color.ORANGE);
                } else {
                    c.setBackground(Color.GREEN);
                }

                return c;
            }
        });

        JScrollPane pane = new JScrollPane(table);
        add(pane, BorderLayout.CENTER);

        // 🔁 FILTER ACTION
        filterBox.addActionListener(e -> {
            loadAlerts(filterBox.getSelectedItem().toString());
        });

        loadAlerts("All"); // default

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadAlerts(String filter) {
        try {
            System.out.println("Loading alerts...");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security", "root", "Archana@2007");

            String query = "";

            // ⏱️ TIME FILTER LOGIC
            if (filter.equals("Today")) {
                query = "SELECT * FROM Intrusion_Alert WHERE DATE(alert_time) = CURDATE()";
            } else if (filter.equals("Last 7 Days")) {
                query = "SELECT * FROM Intrusion_Alert WHERE alert_time >= NOW() - INTERVAL 7 DAY";
            } else {
                query = "SELECT * FROM Intrusion_Alert";
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            boolean highAlertShown = false;

            while (rs.next()) {

                String level = rs.getString("alert_level");

                // 🚨 NOTIFICATION
                if (level.equalsIgnoreCase("High") && !highAlertShown) {
                    JOptionPane.showMessageDialog(this,
                        "⚠ HIGH ALERT DETECTED in Zone " + rs.getInt("zone_id"));
                    highAlertShown = true;
                }

                model.addRow(new Object[]{
                    rs.getInt("alert_id"),
                    rs.getInt("zone_id"),
                    level,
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