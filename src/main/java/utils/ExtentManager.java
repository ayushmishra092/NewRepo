package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static String reportDir = "reports";
    private static String reportPath;

    public static void init(String directory) {
        reportDir = (directory == null || directory.isBlank()) ? "reports" : directory;
        File dir = new File(reportDir);
        if (!dir.exists()) dir.mkdirs();

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        reportPath = reportDir + "/ExtentReport_" + timestamp + ".html";
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(spark);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("Cucumber Test Execution");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        // extent.setSystemInfo("Browser", caps.getBrowserName());
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Tester", "Ayush");
    }

    public static void   startTest(String name) {
        test.set(extent.createTest(name));
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }


    public static String getReportPath() {
        return reportPath;
    }

    // 🔹 Screenshot capture
    private static String takeScreenshot(WebDriver driver, String baseName) {
        try {
            Capabilities caps = ((RemoteWebDriver) driver).getCapabilities();
            String browser = caps.getBrowserName().toLowerCase();
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            File dir = new File(reportDir + "/screenshots");
            if (!dir.exists()) dir.mkdirs();

            String filename = baseName + "_" + browser + "_" + timestamp + ".png";
            File target = new File(dir, filename);

            byte[] data = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Files.write(target.toPath(), data);

            return "./screenshots/" + filename;
        } catch (IOException e) {
            return null;
        }
    }

    // 🔹 Helper methods so you don’t need getTest()
    public static void passWithScreenshot(WebDriver driver, String message, String baseName) {
        if (test.get() == null) return;
        String path = takeScreenshot(driver, baseName);
        test.get().pass(message, MediaEntityBuilder.createScreenCaptureFromPath(path).build());

    }

    public static void failWithScreenshot(WebDriver driver, String message, String baseName) {
        if (test.get() == null) return;
        String path = takeScreenshot(driver, baseName);
        test.get().fail(message, MediaEntityBuilder.createScreenCaptureFromPath(path).build());
    }

    public static void info(String message) {
        if (test.get() == null) return;
        test.get().info(message);
    }
}