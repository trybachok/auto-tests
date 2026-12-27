package config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Properties;

public final class Config {

    private static final Properties DEFAULTS = new Properties();

    static {
        InputStream stream = Config.class.getResourceAsStream("/config.properties");

        if (stream == null) {
            throw new IllegalStateException("Не найден ресурс config.properties");
        }

        try (var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            DEFAULTS.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка чтения config.properties", e);
        }
    }

    private Config() {
    }

    public static String getBaseUrl() {
        return getRequired("base.url");
    }

    public static String getDomain() {
        return getRequired("domain");
    }

    public static Duration getTimeout() {
        long seconds = Long.parseLong(getRequired("timeout"));

        if (seconds <= 0) {
            throw new IllegalStateException("timeout должен быть больше нуля");
        }

        return Duration.ofSeconds(seconds);
    }

    private static String getRequired(String key) {
        String value = System.getProperty(key, DEFAULTS.getProperty(key));

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Не задан параметр " + key);
        }

        return value;
    }

    public static String getAppiumUrl() {
        return getRequired("appium.url");
    }

    public static String getAppPackage() {
        return getRequired("android.app.package");
    }

    public static String getAppActivity() {
        return getRequired("android.app.activity");
    }
}
