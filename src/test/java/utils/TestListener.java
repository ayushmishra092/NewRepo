package utils;

import base.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        // Initialize Extent report once per suite
        ExtentManager.init("reports");
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.startTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.passWithScreenshot(BaseTest.getDriver(),
                "Test Passed", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.failWithScreenshot(BaseTest.getDriver(),
                result.getThrowable().getMessage(), result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.info("Test Skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
        System.out.println("Extent Report generated at: " + ExtentManager.getReportPath());
    }
}