
package airestume.database;

import airestume.models.Resume;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResumeDAO {

    public boolean saveResume(int userId, Resume resume) {

        if (resume == null || resume.getResumeFile() == null) {
            return false;
        }

        String sql = """
                INSERT INTO resumes
                (user_id, file_name, job_role, job_description)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);
                statement.setString(
                        2, resume.getResumeFile().getName()
                );
                statement.setString(3, resume.getJobRole());
                statement.setString(4, resume.getJobDescription());

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error saving resume.");
            e.printStackTrace();
            return false;
        }
    }

    public int getLatestResumeId(int userId, String fileName) {

        String sql = """
                SELECT resume_id
                FROM resumes
                WHERE user_id = ? AND file_name = ?
                ORDER BY uploaded_at DESC, resume_id DESC
                LIMIT 1
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return -1;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);
                statement.setString(2, fileName);

                try (ResultSet resultSet =
                             statement.executeQuery()) {

                    if (resultSet.next()) {
                        return resultSet.getInt("resume_id");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving resume ID.");
            e.printStackTrace();
        }

        return -1;
    }

    public void displayUserResumes(int userId) {

        String sql = """
                SELECT resume_id, file_name, job_role, uploaded_at
                FROM resumes
                WHERE user_id = ?
                ORDER BY uploaded_at DESC
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);

                try (ResultSet resultSet =
                             statement.executeQuery()) {

                    while (resultSet.next()) {

                        System.out.println(
                                "Resume ID: " +
                                        resultSet.getInt("resume_id")
                        );

                        System.out.println(
                                "File: " +
                                        resultSet.getString("file_name")
                        );

                        System.out.println(
                                "Job Role: " +
                                        resultSet.getString("job_role")
                        );

                        System.out.println(
                                "Uploaded: " +
                                        resultSet.getTimestamp("uploaded_at")
                        );

                        System.out.println("--------------------");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving resumes.");
            e.printStackTrace();
        }
    }
}
