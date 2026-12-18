package airestume;

import airestume.authentication.LoginFrame;
import airestume.database.DatabaseInitializer;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                System.out.println("Using default application theme.");
            }

            // Initialize the database
            boolean databaseReady =
                    DatabaseInitializer.initializeDatabase();

            if (databaseReady) {
                System.out.println("Database is ready.");
            } else {
                System.out.println(
                        "Database is unavailable. Check MySQL settings."
                );
            }

            // Open the login screen
            new LoginFrame();
        });
    }
}