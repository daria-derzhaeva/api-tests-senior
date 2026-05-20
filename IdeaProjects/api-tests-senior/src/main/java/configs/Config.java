package configs;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = Config.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties file was not found");
            }

            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    private Config() {
    }

    public enum Property {
        BASE_URL("base.url"),
        ADMIN_AUTH("admin.auth"),
        DEFAULT_PASSWORD("default.password");

        private final String key;

        Property(String key) {
            this.key = key;
        }

        public String getKey() {
            return key;
        }
    }

    public static String getProperty(Property property) {
        return PROPERTIES.getProperty(property.getKey());
    }

    public static String getBaseUrl() {
        return getProperty(Property.BASE_URL);
    }

    public static String getAdminAuth() {
        return getProperty(Property.ADMIN_AUTH);
    }

    public static String getDefaultPassword() {
        return getProperty(Property.DEFAULT_PASSWORD);
    }
}