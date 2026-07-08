import java.io.*;
import java.sql.*;

public class DataLoader {

    public static void loadCSVToDatabase() {
        try {
            InputStream is = DataLoader.class
                    .getClassLoader()
                    .getResourceAsStream("sensor_data_1000.csv");

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/border_security",
                "root",
                "Archana@2007"   // your password
            );

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String query = "INSERT INTO Sensor_Readings(sensor_id, zone_id, motion_level, vibration_level, temperature) VALUES (?, ?, ?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, Integer.parseInt(data[0]));
                ps.setInt(2, Integer.parseInt(data[1]));
                ps.setInt(3, Integer.parseInt(data[2]));
                ps.setInt(4, Integer.parseInt(data[3]));
                ps.setDouble(5, Double.parseDouble(data[4]));

                ps.executeUpdate();
            }

            con.close();
            System.out.println("✅ Dataset Loaded Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 👇 ADD MAIN METHOD HERE
    public static void main(String[] args) {
        loadCSVToDatabase();
    }
}