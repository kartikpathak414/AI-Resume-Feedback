public static String getPassword() {
    String password = System.getProperty("MYSQL_PASSWORD");

    if (password == null || password.isBlank()) {
        password = System.getenv("MYSQL_PASSWORD");
    }

    if (password == null || password.isBlank()) {
        throw new IllegalStateException(
                "MYSQL_PASSWORD is not configured. Set it as an environment variable."
        );
    }

    return password;
}

