package petservice;

import java.sql.*;
import java.util.Scanner;

public class ReminderManager {
    private Connection conn;
    private Scanner sc;

    public ReminderManager(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addReminder() {
        try {
            System.out.print("Enter Pet ID: ");
            int petId = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Message: ");
            String msg = sc.nextLine();
            System.out.print("Enter Reminder Date (yyyy-mm-dd): ");
            String rDate = sc.nextLine();

            String sql = "INSERT INTO reminders(pet_id, message, reminder_date) VALUES(?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, petId);
            ps.setString(2, msg);
            ps.setString(3, rDate);
            ps.executeUpdate();

            System.out.println("✅ Reminder added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewReminders() {
        try {
            String sql = "SELECT * FROM reminders";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("reminder_id") + " | " +
                                   rs.getInt("pet_id") + " | " +
                                   rs.getString("message") + " | " +
                                   rs.getDate("reminder_date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
