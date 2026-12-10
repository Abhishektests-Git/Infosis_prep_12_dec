package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {

    private static final Properties prop = new Properties();

    static {
        String propFilePath = System.getProperty("user.dir")
                + "/src/test/resources/config.properties";
        try (FileInputStream fis = new FileInputStream(propFilePath)) {
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("config.properties file could not be loaded", e);
        }
    }

    public static String getProperty(String propertyName) {
        String value = prop.getProperty(propertyName);
        if (value == null) {
            throw new RuntimeException("Property '" + propertyName + "' not found in config.properties");
        }
        return value;
    }
}