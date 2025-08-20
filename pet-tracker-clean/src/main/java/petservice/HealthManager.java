package petservice;

import java.sql.*;
import java.util.Scanner;

public class HealthManager {
    private Connection conn;
    private Scanner sc;

    public HealthManager(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addHealthRecord() {
        try {
            System.out.print("Enter Pet ID: ");
            int petId = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Description: ");
            String desc = sc.nextLine();
            System.out.print("Enter Visit Date (yyyy-mm-dd): ");
            String visitDate = sc.nextLine();

            String sql = "INSERT INTO health_records(pet_id, description, visit_date) VALUES(?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, petId);
            ps.setString(2, desc);
            ps.setString(3, visitDate);
            ps.executeUpdate();

            System.out.println("✅ Health record added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewHealthRecords() {
        try {
            String sql = "SELECT * FROM health_records";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("record_id") + " | " +
                                   rs.getInt("pet_id") + " | " +
                                   rs.getString("description") + " | " +
                                   rs.getDate("visit_date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
