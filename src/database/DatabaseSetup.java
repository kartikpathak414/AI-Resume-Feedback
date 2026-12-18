package airestume.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    public static void createTables() {

        String usersTable = """
                CREATE TABLE IF NOT EXISTS users (
                    user_id INT AUTO_INCREMENT PRIMARY KEY,
                    full_name VARCHAR(100) NOT NULL,
                    email VARCHAR(150) NOT NULL UNIQUE,
                    password_hash VARCHAR(255) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

        String resumesTable = """
                CREATE TABLE IF NOT EXISTS resumes (
                    resume_id INT AUTO_INCREMENT PRIMARY KEY,
                    user_id INT NOT NULL,
                    file_name VARCHAR(255) NOT NULL,
                    job_role VARCHAR(150),
                    job_description TEXT,
                    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (user_id)
                        REFERENCES users(user_id)
                        ON DELETE CASCADE
                )
                """;

        String analysisTable = """
                CREATE TABLE IF NOT EXISTS analysis (
                    analysis_id INT AUTO_INCREMENT PRIMARY KEY,
                    user_id INT NOT NULL,
                    resume_id INT NOT NULL,
                    overall_score INT NOT NULL,
                    skills_score INT NOT NULL,
                    experience_score INT NOT NULL,
                    formatting_score INT NOT NULL,
                    feedback TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (user_id)
                        REFERENCES users(user_id)
                        ON DELETE CASCADE,
                    FOREIGN KEY (resume_id)
                        REFERENCES resumes(resume_id)
                        ON DELETE CASCADE
                )
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection unavailable.");
                return;
            }

            try (Statement statement = connection.createStatement()) {

                statement.executeUpdate(usersTable);
                statement.executeUpdate(resumesTable);
                statement.executeUpdate(analysisTable);

                System.out.println(
                        "All database tables created successfully."
                );
            }

        } catch (SQLException e) {
            System.out.println("Error creating database tables.");
            e.printStackTrace();
        }
    }
}