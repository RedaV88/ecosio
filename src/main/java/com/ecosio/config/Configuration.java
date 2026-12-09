package com.ecosio.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Configuration {

    private static final Properties FILE = load();

    private Configuration() {
    }

    public static String baseUrl() {
        return require("base.url");
    }

    public static String apiBaseUrl() {
        return require("api.base.url");
    }

    public static String browser() {
        return require("browser");
    }

    public static String standardUsername() {
        return require("user.standard.username");
    }

    public static String standardPassword() {
        return require("user.standard.password");
    }

    public static String lockedOutUsername() {
        return require("user.locked-out.username");
    }

    public static String lockedOutPassword() {
        return require("user.locked-out.password");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(require("headless"));
    }

    public static int timeoutSeconds() {
        return positiveSeconds("timeout.seconds");
    }

    public static int pageLoadTimeoutSeconds() {
        return positiveSeconds("page.load.timeout.seconds");
    }

    private static int positiveSeconds(String key) {
        int seconds = Integer.parseInt(require(key));
        if (seconds <= 0) {
            throw new IllegalStateException(key + " must be a positive number");
        }
        return seconds;
    }

    private static String require(String key) {
        String value = firstNonBlank(System.getProperty(key), fromEnvironment(key), FILE.getProperty(key));
        if (value == null) {
            throw new IllegalStateException("Missing configuration '" + key + "'");
        }
        return value;
    }

    private static String fromEnvironment(String key) {
        String envKey = switch (key) {
            case "browser" -> "BROWSER";
            case "headless" -> "HEADLESS";
            case "base.url" -> "BASE_URL";
            case "api.base.url" -> "API_BASE_URL";
            case "timeout.seconds" -> "TIMEOUT_SECONDS";
            case "page.load.timeout.seconds" -> "PAGE_LOAD_TIMEOUT_SECONDS";
            case "user.standard.username" -> "USER_STANDARD_USERNAME";
            case "user.standard.password" -> "USER_STANDARD_PASSWORD";
            case "user.locked-out.username" -> "USER_LOCKED_OUT_USERNAME";
            case "user.locked-out.password" -> "USER_LOCKED_OUT_PASSWORD";
            default -> null;
        };
        return envKey == null ? null : System.getenv(envKey);
    }

    private static String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value.trim();
            }
        }
        return null;
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream input = Configuration.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties is not on the classpath");
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not read config.properties", ex);
        }
        return properties;
    }
}
