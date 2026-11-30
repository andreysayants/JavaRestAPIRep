package lib;

public class Config {
    public static final String BASE_URL = getEnv("BASE_URL", "https://playground.learnqa.ru/api/user/");
    public static final String USER_EMAIL = getEnv("USER_EMAIL", "vinkotov@example.com");
    public static final String USER_PASSWORD = getEnv("USER_PASSWORD", "1234");

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        if (value == null || value.isEmpty()) {
            value = System.getProperty(key);
        }
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }
}
