package petservice;

import java.sql.*;
import java.util.Scanner;

public class PetManager {
    private Connection conn;
    private Scanner sc;

    public PetManager(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addPet() {
        try {
            System.out.print("Enter Pet Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Pet Type: ");
            String type = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Owner Name: ");
            String owner = sc.nextLine();

            String sql = "INSERT INTO pets(name, type, age, owner_name) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, type);
            ps.setInt(3, age);
            ps.setString(4, owner);
            ps.executeUpdate();

            System.out.println("✅ Pet added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewPets() {
        try {
            String sql = "SELECT * FROM pets";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("pet_id") + " | " +
                                   rs.getString("name") + " | " +
                                   rs.getString("type") + " | " +
                                   rs.getInt("age") + " | " +
                                   rs.getString("owner_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
