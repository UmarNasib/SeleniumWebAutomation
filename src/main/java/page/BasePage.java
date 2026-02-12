package page;

import com.assertthat.selenium_shutterbug.core.Shutterbug;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public class BasePage {
    protected WebDriver driver;

    /**
     * This method initializes the WebDriver and the PageFactory elements.
     * It is called automatically by BasePageFactory.
     */
    public void initialize(final WebDriver webdriver) {
        this.driver = webdriver;
        PageFactory.initElements(driver, this);
    }

    protected String isAt() {
        return driver.getTitle();
    }

    public void captureScreenshot(String fileName) {
        Shutterbug.shootPage(driver)
                .withName(fileName)
                .save(configuration().baseReportPath() + configuration().baseScreenshotPath());
    }
}