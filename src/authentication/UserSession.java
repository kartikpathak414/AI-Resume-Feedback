package airestume.authentication;

import airestume.models.User;

public class UserSession {

    private static User currentUser;

    private UserSession() {
        // Prevent object creation.
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static int getCurrentUserId() {
        if (currentUser == null) {
            return -1;
        }

        return currentUser.getUserId();
    }

    public static String getCurrentUserName() {
        if (currentUser == null) {
            return "Guest";
        }

        return currentUser.getFullName();
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static void logout() {
        currentUser = null;
    }
}