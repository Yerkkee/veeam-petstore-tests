package com.yerke.petstore.utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class EnvConfig {
    private static final String ENV = System.getProperty("env", "dev");
    private static final Properties PROPS = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();
        String fileName = ENV + ".properties";
        try {
            InputStream inputStream = EnvConfig.class
                    .getClassLoader()
                    .getResourceAsStream(fileName);
            if (inputStream == null) {
                throw new RuntimeException("File not found: " + fileName);
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("File not found: " + fileName);
        }
        return properties;
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String get(String key) {
        return PROPS.getProperty(key);
    }

}
