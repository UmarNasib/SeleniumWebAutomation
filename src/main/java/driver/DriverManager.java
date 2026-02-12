package driver;

import org.openqa.selenium.WebDriver;
import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public final class DriverManager {
    public static WebDriver driver;

    private DriverManager() {}

    public static WebDriver createDriver() {
        if (driver == null) {
            driver = BrowserFactory.valueOf(configuration().browser().toUpperCase()).initializeDriver();
        }
        return driver;
    }
}