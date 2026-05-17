package com.demo.framework.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {

    private static Properties properties;

    static {

        try {

            properties = new Properties();

            FileInputStream fis = new FileInputStream(
                    "src/main/resources/config/config.properties"
            );

            properties.load(fis);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getProperty(String key) {

        return System.getProperty(
                key,
                properties.getProperty(key)
        );
    }
}