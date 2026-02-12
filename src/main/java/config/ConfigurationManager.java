package config;

import org.aeonbits.owner.ConfigCache;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public final class ConfigurationManager {
    private ConfigurationManager() {}

    public static Configuration configuration() {
        return ConfigCache.getOrCreate(Configuration.class);
    }
}