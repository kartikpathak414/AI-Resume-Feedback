
package airestume.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/airesume_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    public static Connection getConnection() {

        String password = DatabaseConfig.getPassword();

        if (password == null || password.isBlank()) {
            System.out.println("MySQL password is missing.");
            return null;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    URL,
                    DatabaseConfig.USERNAME,
                    password
            );

            System.out.println("MySQL connection successful!");
            return connection;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}
