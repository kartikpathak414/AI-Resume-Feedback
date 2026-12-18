
package airestume.authentication;

import airestume.database.UserDAO;
import airestume.models.User;

public class AuthService {

    private static final UserDAO userDAO = new UserDAO();

    public static boolean signup(
            String name,
            String email,
            String password
    ) {
        if (name == null || email == null || password == null) {
            return false;
        }

        name = name.trim();
        email = email.trim().toLowerCase();

        if (name.isEmpty() ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") ||
                password.length() < 8) {
            return false;
        }

        if (userDAO.emailExists(email)) {
            return false;
        }

        User user = new User(name, email, password);

        return userDAO.saveUser(user);
    }

    public static boolean login(String email, String password) {
        if (email == null || password == null) {
            return false;
        }

        return userDAO.authenticate(email, password);
    }

    public static boolean emailExists(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return userDAO.emailExists(email);
    }
}