package petservice;

import java.sql.*;
import java.util.Scanner;

public class VaccinationManager {
    private Connection conn;
    private Scanner sc;

    public VaccinationManager(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addVaccination() {
        try {
            System.out.print("Enter Pet ID: ");
            int petId = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Vaccine Name: ");
            String vacName = sc.nextLine();
            System.out.print("Enter Vaccine Date (yyyy-mm-dd): ");
            String vacDate = sc.nextLine();
            System.out.print("Enter Next Due Date (yyyy-mm-dd): ");
            String nextDue = sc.nextLine();

            String sql = "INSERT INTO vaccinations(pet_id, vac_name, vac_date, next_due_date) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, petId);
            ps.setString(2, vacName);
            ps.setString(3, vacDate);
            ps.setString(4, nextDue);
            ps.executeUpdate();

            System.out.println("✅ Vaccination added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewVaccinations() {
        try {
            String sql = "SELECT * FROM vaccinations";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("vac_id") + " | " +
                                   rs.getInt("pet_id") + " | " +
                                   rs.getString("vac_name") + " | " +
                                   rs.getDate("vac_date") + " | " +
                                   rs.getDate("next_due_date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
