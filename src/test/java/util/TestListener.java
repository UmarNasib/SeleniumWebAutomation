package util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import config.ReportManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;
import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public class TestListener implements ITestListener {
    private static final ExtentReports REPORT = ReportManager.createReport();

    @Override
    public void onTestSuccess(final ITestResult result) {
        ITestNGMethod method = result.getMethod();
        String testData = result.getParameters()[0].toString();
        REPORT.createTest(method.getMethodName())
                .assignCategory(method.getRealClass().getSimpleName())
                .pass(String.format("Test Data: %s", testData));
    }

    @Override
    public void onTestFailure(final ITestResult result) {
        ITestNGMethod method = result.getMethod();
        String testData = result.getParameters()[0].toString();
        REPORT.createTest(method.getMethodName())
                .assignCategory(method.getRealClass().getSimpleName())
                .fail(String.format("Test Data: %s", testData))
                .fail(result.getThrowable(),
                        MediaEntityBuilder.createScreenCaptureFromPath(
                                String.format("%s%s.png", configuration().baseScreenshotPath(), method.getMethodName())).build());
    }

    @Override
    public void onFinish(final ITestContext context) {
        REPORT.flush();
    }
}