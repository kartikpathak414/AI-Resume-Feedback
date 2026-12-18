
package airestume.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AnalysisDAO {

    public boolean saveAnalysis(
            int userId,
            int resumeId,
            int overallScore,
            int skillsScore,
            int experienceScore,
            int formattingScore,
            String feedback
    ) {

        if (userId <= 0 || resumeId <= 0 ||
                !isValidScore(overallScore) ||
                !isValidScore(skillsScore) ||
                !isValidScore(experienceScore) ||
                !isValidScore(formattingScore)) {
            return false;
        }

        String sql = """
                INSERT INTO analysis
                (user_id, resume_id, overall_score,
                 skills_score, experience_score,
                 formatting_score, feedback)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);
                statement.setInt(2, resumeId);
                statement.setInt(3, overallScore);
                statement.setInt(4, skillsScore);
                statement.setInt(5, experienceScore);
                statement.setInt(6, formattingScore);
                statement.setString(7, feedback);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error saving analysis.");
            e.printStackTrace();
            return false;
        }
    }

    public AnalysisData getLatestAnalysis(int userId, int resumeId) {

        if (userId <= 0 || resumeId <= 0) {
            return null;
        }

        String sql = """
                SELECT overall_score, skills_score,
                       experience_score, formatting_score, feedback
                FROM analysis
                WHERE user_id = ? AND resume_id = ?
                ORDER BY created_at DESC, analysis_id DESC
                LIMIT 1
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, userId);
                statement.setInt(2, resumeId);

                try (ResultSet resultSet =
                             statement.executeQuery()) {

                    if (resultSet.next()) {
                        return new AnalysisData(
                                resultSet.getInt("overall_score"),
                                resultSet.getInt("skills_score"),
                                resultSet.getInt("experience_score"),
                                resultSet.getInt("formatting_score"),
                                resultSet.getString("feedback")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving analysis.");
            e.printStackTrace();
        }

        return null;
    }

    private boolean isValidScore(int score) {
        return score >= 0 && score <= 100;
    }

    public static class AnalysisData {

        private final int overallScore;
        private final int skillsScore;
        private final int experienceScore;
        private final int formattingScore;
        private final String feedback;

        public AnalysisData(
                int overallScore,
                int skillsScore,
                int experienceScore,
                int formattingScore,
                String feedback
        ) {
            this.overallScore = overallScore;
            this.skillsScore = skillsScore;
            this.experienceScore = experienceScore;
            this.formattingScore = formattingScore;
            this.feedback = feedback;
        }

        public int getOverallScore() {
            return overallScore;
        }

        public int getSkillsScore() {
            return skillsScore;
        }

        public int getExperienceScore() {
            return experienceScore;
        }

        public int getFormattingScore() {
            return formattingScore;
        }

        public String getFeedback() {
            return feedback;
        }
    }
}
