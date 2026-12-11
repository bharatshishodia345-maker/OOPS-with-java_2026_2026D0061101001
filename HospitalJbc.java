import java.sql.*;

public class HospitalJbc {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospital";
        String user = "root";
        String pass = "1234";

        try {
            // 1. Load Driver & Connect
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);

            // (ii-a) INSERT Patient
            PreparedStatement ps1 = conn.prepareStatement("INSERT INTO patient VALUES (?, ?, ?, ?)");
            ps1.setInt(1, 101);
            ps1.setString(2, "Amit");
            ps1.setInt(3, 30);
            ps1.setString(4, "Fever");
            ps1.executeUpdate();
            System.out.println("Patient Inserted!");

            // (ii-b) DISPLAY All Patients
            PreparedStatement ps2 = conn.prepareStatement("SELECT * FROM patient");
            ResultSet rs = ps2.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4));
            }

            // (iii-a) UPDATE Diagnosis
            PreparedStatement ps3 = conn.prepareStatement("UPDATE patient SET diagnosis = ? WHERE patient_id = ?");
            ps3.setString(1, "Dengue");
            ps3.setInt(2, 101);
            ps3.executeUpdate();
            System.out.println("Diagnosis Updated!");

            // (iii-b) DELETE Patient
            PreparedStatement ps4 = conn.prepareStatement("DELETE FROM patient WHERE patient_id = ?");
            ps4.setInt(1, 101);
            ps4.executeUpdate();
            System.out.println("Patient Deleted!");

            conn.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}