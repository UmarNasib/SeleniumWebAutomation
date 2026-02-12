package util;

import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public final class WebUtils {
    private WebUtils() {}

    public static String getWebUrl(String path) {
        return configuration().baseUrl() + path;
    }
}