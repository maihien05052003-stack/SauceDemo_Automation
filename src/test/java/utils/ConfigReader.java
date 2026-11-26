package utils;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    // Load file config
    static {
        try {
            properties = new Properties();

            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException(
                        "Cannot find config.properties"
                );
            }

            properties.load(input);
            input.close();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to load config.properties", e
            );
        }
    }

    // Get value by key
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
