import java.util.Date;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import com.vtiger.Organization.UtilityClassObject;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ListenerImplementation implements ITestListener, ISuiteListener {

    private static final String UtilityClassObject = null;
	private static final String Status = null;
	public ExtentReports report;
    public ExtentTest test;

    // Suite Execution Started
    @Override
    public void onStart(ISuite suite) {

        System.out.println("------ Suite Execution Started ------");

        String date = new Date().toString().replace(" ", "").replace(":", "");

        ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/report_" + date + ".html");

        spark.config().setDocumentTitle("Extent Report");
        spark.config().setReportName("Report");
        spark.config().setTheme(Theme.DARK);

        report = new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("OS", "Windows 11");
    }
 
    // Suite Execution Finished
    @Override
    public void onFinish(ISuite suite) {

        System.out.println("------ Suite Execution Finished ------");

        report.flush();
    }

    // Test Execution Started
    @Override
    public void onTestStart(ITestResult result) {

        System.out.println(result.getMethod().getMethodName() + " ------ Execution Started ------");
        test = report.createTest(result.getMethod().getMethodName());
        UtilityClassObject.setTest(test);

        UtilityClassObject.getTest().log(Status.INFO,"------ Execution Started ------");
    }

    // Test Execution Successful
    @Override
    public void onTestSuccess(ITestResult result) {

    System.out.println(result.getMethod().getMethodName()+ " ------ Execution Successful ------");

        UtilityClassObject.getTest().log(Status.PASS,"------ Execution Successful ------");
    }

    // Test Execution Failed
    @Override
    public void onTestFailure(ITestResult result) {
    	System.out.println(result.getMethod().getMethodName() + " ------ Execution Failed ------");

        UtilityClassObject.getTest().log( Status.FAIL, "------ Execution Failed ------");

        try {

            TakesScreenshot ts =(TakesScreenshot) UtilityClassObject.getDriver();

            String src = ts.getScreenshotAs(OutputType.BASE64);

            UtilityClassObject.getTest().addScreenCaptureFromBase64String(src, result.getMethod().getMethodName());

            UtilityClassObject.getTest().log( Status.FAIL, result.getThrowable());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Test Execution Skipped
    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(result.getMethod().getMethodName() + " ------ Execution Skipped ------");

        UtilityClassObject.getTest().log( Status.SKIP, "------ Execution Skipped ------");
    }
}