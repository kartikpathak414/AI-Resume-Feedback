
package airestume.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseInitializer {

    private static final String SERVER_URL =
            "jdbc:mysql://127.0.0.1:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String DATABASE_NAME = "airesume_db";

    public static boolean initializeDatabase() {

        String password = DatabaseConfig.getPassword();

        if (password == null || password.isBlank()) {
            System.out.println("MySQL password is missing.");
            return false;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL server
            try (Connection connection = DriverManager.getConnection(
                    SERVER_URL,
                    DatabaseConfig.USERNAME,
                    password
            );
                 Statement statement = connection.createStatement()) {

                System.out.println("MySQL connected successfully!");

                // Create database if it does not exist
                statement.executeUpdate(
                        "CREATE DATABASE IF NOT EXISTS " + DATABASE_NAME
                );

                System.out.println("Database created or already exists.");
            }

            // Create database tables
            DatabaseSetup.createTables();

            System.out.println("Database initialization completed successfully!");

            return true;

        } catch (Exception e) {
            System.out.println("Database initialization failed.");
            e.printStackTrace();
            return false;
        }
    }
}
