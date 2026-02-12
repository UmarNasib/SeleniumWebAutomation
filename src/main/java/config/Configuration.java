package config;

import org.aeonbits.owner.Config;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
@Config.Sources({"classpath:general.properties"})
public interface Configuration extends Config {
    @Key("browser")
    String browser();

    @Key("timeout")
    int timeout();

    @Key("headless")
    Boolean headless();

    @Key("base.url")
    String baseUrl();

    @Key("base.test.data.web.path")
    String baseTestDataWebPath();

    @Key("base.report.path")
    String baseReportPath();

    @Key("base.screenshot.path")
    String baseScreenshotPath();
}