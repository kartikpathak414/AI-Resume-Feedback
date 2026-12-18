package airestume.database;

import airestume.models.User;
import airestume.utils.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public boolean saveUser(User user) {

        if (user == null ||
                user.getFullName() == null ||
                user.getEmail() == null ||
                user.getPassword() == null) {
            return false;
        }

        String name = user.getFullName().trim();
        String email = user.getEmail().trim().toLowerCase();
        String password = user.getPassword();

        if (name.isEmpty() || email.isEmpty() || password.length() < 8) {
            return false;
        }

        String sql = """
                INSERT INTO users
                (full_name, email, password_hash)
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return false;
            }

            String passwordHash = PasswordUtil.hashPassword(password);

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, name);
                statement.setString(2, email);
                statement.setString(3, passwordHash);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Unable to save user.");
            e.printStackTrace();
            return false;
        }
    }

    public User findUserByEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        String sql = """
                SELECT user_id, full_name, email, password_hash
                FROM users
                WHERE email = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            if (connection == null) {
                return null;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, email.trim().toLowerCase());

                try (ResultSet resultSet = statement.executeQuery()) {

                    if (resultSet.next()) {
                        return new User(
                                resultSet.getInt("user_id"),
                                resultSet.getString("full_name"),
                                resultSet.getString("email"),
                                resultSet.getString("password_hash")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to find user.");
            e.printStackTrace();
        }

        return null;
    }

    public boolean authenticate(String email, String password) {

        if (password == null) {
            return false;
        }

        User user = findUserByEmail(email);

        if (user == null) {
            return false;
        }

        return PasswordUtil.verifyPassword(
                password,
                user.getPassword()
        );
    }

    public boolean emailExists(String email) {
        return findUserByEmail(email) != null;
    }
}
