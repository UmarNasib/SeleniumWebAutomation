package config;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.text.SimpleDateFormat;
import java.util.Date;
import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public class ReportManager {
    private ReportManager() {}

    public static ExtentReports createReport() {
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
        String fileName = String.format("%sTestReport_%s.html", configuration().baseReportPath(), currentDate);

        ExtentReports extentReport = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter(fileName);
        extentReport.attachReporter(spark);

        return extentReport;
    }
}