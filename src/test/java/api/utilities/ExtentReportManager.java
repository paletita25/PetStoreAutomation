package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportManager implements ITestListener {
    private static ExtentReports extentReports;
    private static ExtentSparkReporter sparkReporter;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ITestListener.super.onTestStart(result);
        initializeReport();
        String testName = result.getMethod().getMethodName();
        ExtentTest test = extentReports.createTest(testName);
        extentTest.set(test);
        extentTest.get().log( Status.INFO, "Test started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().log( Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().log( Status.FAIL, "Test failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        extentTest.get().log( Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish( org.testng.ITestContext context) {
        if (extentReports != null) {
            extentReports.flush();
        } extentTest.remove();
    }

    public static void logPass(String message) {
        extentTest.get().log( Status.PASS, message);
    }

    private static void initializeReport() {

        if (extentReports == null) {
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("API Automation Test Report PetStore");
            sparkReporter.config().setReportName("REST-Assured Test Results");

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);
            extentReports.setSystemInfo("Application", "PetStore V2");
            extentReports.setSystemInfo("Operating System: ", System.getProperty("os.name"));
            extentReports.setSystemInfo("Username: ", System.getProperty("user.name"));
            extentReports.setSystemInfo("Environment: ", "QA");
        }



    }
}
