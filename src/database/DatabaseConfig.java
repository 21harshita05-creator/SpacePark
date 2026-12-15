
package database;

public final class DatabaseConfig {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/spacepark"
            + "?useSSL=false&serverTimezone=UTC";

    private static final String URL =
            getEnv("SPACEPARK_DB_URL", DEFAULT_URL);

    private static final String USER =
            getEnv("SPACEPARK_DB_USER", "root");

    private static final String PASSWORD =
            getEnv("SPACEPARK_DB_PASSWORD", "");

    private DatabaseConfig() {
        // Prevent object creation
    }

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        return value.trim();
    }

    public static String getUrl() {
        return URL;
    }

    public static String getUser() {
        return USER;
    }

    public static String getPassword() {
        return PASSWORD;
    }
}
