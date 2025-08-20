package petservice;

import java.sql.Connection;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("❌ Failed to connect to database.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        PetManager petManager = new PetManager(conn, sc);
        VaccinationManager vacManager = new VaccinationManager(conn, sc);
        HealthManager healthManager = new HealthManager(conn, sc);
        ReminderManager reminderManager = new ReminderManager(conn, sc);

        while (true) {
            System.out.println("\n=== Pet Care System ===");
            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Add Vaccination");
            System.out.println("4. View Vaccinations");
            System.out.println("5. Add Health Record");
            System.out.println("6. View Health Records");
            System.out.println("7. Add Reminder");
            System.out.println("8. View Reminders");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: petManager.addPet(); break;
                case 2: petManager.viewPets(); break;
                case 3: vacManager.addVaccination(); break;
                case 4: vacManager.viewVaccinations(); break;
                case 5: healthManager.addHealthRecord(); break;
                case 6: healthManager.viewHealthRecords(); break;
                case 7: reminderManager.addReminder(); break;
                case 8: reminderManager.viewReminders(); break;
                case 9: 
                    System.out.println("✅ Exiting...");
                    sc.close();
                    return;
                default: System.out.println("❌ Invalid choice.");
            }
        }
    }
}
