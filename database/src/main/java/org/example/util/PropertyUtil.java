package org.example.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class PropertyUtil {
    private static final Properties PROPERTIES = new Properties();
    private static final String APPLICATION_PROPERTIES = "application.properties";

    static {
        loadFile();
    }

    private PropertyUtil() {
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }

    private static void loadFile() {

        try (InputStream stream = PropertyUtil.class.getClassLoader().getResourceAsStream(APPLICATION_PROPERTIES)) {
            PROPERTIES.load(stream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
