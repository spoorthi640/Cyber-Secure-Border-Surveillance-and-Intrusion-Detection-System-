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
import javax.sound.sampled.*;
import java.io.InputStream;

public class SensorReadingsPage extends JFrame {

    JTable table;
    DefaultTableModel model;
    JLabel alertLabel;

    boolean alarmTriggered = false;

    public SensorReadingsPage() {

        setTitle("Live Sensor Readings");
        setSize(750, 450);
        setLayout(new BorderLayout());

        // 🔴 Top Alert Label
        alertLabel = new JLabel("System Normal", SwingConstants.CENTER);
        alertLabel.setFont(new Font("Arial", Font.BOLD, 18));
        alertLabel.setForeground(Color.GREEN);
        add(alertLabel, BorderLayout.NORTH);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Reading ID");
        model.addColumn("Sensor ID");
        model.addColumn("Zone ID");
        model.addColumn("Motion");
        model.addColumn("Vibration");
        model.addColumn("Temperature");
        model.addColumn("Time");
        model.addColumn("Detection");
        model.addColumn("Integrity");

        // 🎨 Highlight suspicious rows
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {

            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                int motion = Integer.parseInt(
                        table.getValueAt(row, 3).toString());

                int vibration = Integer.parseInt(
                        table.getValueAt(row, 4).toString());

                if (motion > 80 || vibration > 70) {
                    c.setBackground(Color.PINK);
                } else {
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        });

        JScrollPane pane = new JScrollPane(table);
        add(pane, BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh");
        add(refreshBtn, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> {
            alarmTriggered = false; // reset
            loadReadings();
        });

        loadReadings();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🔊 Play Alarm Sound
    public void playAlarm() {
    try {
        InputStream is = getClass()
            .getClassLoader()
            .getResourceAsStream("alarm.wav");

        AudioInputStream audioStream = AudioSystem.getAudioInputStream(is);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public void loadReadings() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/border_security",
                    "root",
                    "Archana@2007");

            String query = "SELECT * FROM Sensor_Readings";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            boolean intrusionFound = false;

            while (rs.next()) {

                int motion = rs.getInt("motion_level");
                int vibration = rs.getInt("vibration_level");

                String detection;

                // 🚨 Intrusion Logic
                if (motion > 80 && vibration > 70) {

                    detection = "🚨 Intrusion";
                    intrusionFound = true;

                    if (!alarmTriggered) {

                        playAlarm();

                        JOptionPane.showMessageDialog(
                                this,
                                "🚨 Intrusion Detected in Zone "
                                + rs.getInt("zone_id"));

                        alarmTriggered = true;
                    }

                } else if (motion > 80 || vibration > 70) {

                    detection = "⚠ Suspicious";

                } else {

                    detection = "✅ Normal";
                }

                // 🔐 Integrity Check
                String hash = rs.getString("data_hash");

                String integrity;

                if (hash != null && !hash.isEmpty()) {
                    integrity = "✅ Secure";
                } else {
                    integrity = "❌ Tampered";
                }

                model.addRow(new Object[]{
                    rs.getInt("reading_id"),
                    rs.getInt("sensor_id"),
                    rs.getInt("zone_id"),
                    motion,
                    vibration,
                    rs.getDouble("temperature"),
                    rs.getString("recorded_time"),
                    detection,
                    integrity
                });
            }

            // 🔴 Update Alert Label
            if (intrusionFound) {
                alertLabel.setText("🚨 ALERT ACTIVE");
                alertLabel.setForeground(Color.RED);
            } else {
                alertLabel.setText("System Normal");
                alertLabel.setForeground(Color.GREEN);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}