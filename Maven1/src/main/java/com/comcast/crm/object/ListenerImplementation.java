package com.comcast.crm.object;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import GenericUtility.UtilityClassObject;

public class ListenerImplementation implements ITestListener, ISuiteListener {

	private static ExtentReports report;

	@Override
	public void onStart(ISuite suite) {
		File reportDir = new File("./AdvanceReports");
		if (!reportDir.exists()) {
			reportDir.mkdirs();
		}

		String timestamp = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/report_" + timestamp + ".html");
		spark.config().setDocumentTitle("CRM Execution Report");
		spark.config().setReportName("Automation Test Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", System.getProperty("os.name"));
		report.setSystemInfo("Java Version", System.getProperty("java.version"));
	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		if (report != null) {
			ExtentTest test = report.createTest(methodName);
			UtilityClassObject.setTest(test);
			if (UtilityClassObject.getTest() != null) {
				UtilityClassObject.getTest().log(Status.INFO, methodName + " ====> STARTED <====");
			}
		}
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		if (UtilityClassObject.getTest() != null) {
			UtilityClassObject.getTest().log(Status.PASS, methodName + " ====> PASSED <====");
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		if (UtilityClassObject.getTest() != null) {
			UtilityClassObject.getTest().log(Status.FAIL, methodName + " ====> FAILED <====");
			if (result.getThrowable() != null) {
				UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
			}
		}

		if (UtilityClassObject.getDriver() instanceof TakesScreenshot) {
			TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
			String base64Screenshot = ts.getScreenshotAs(OutputType.BASE64);
			if (UtilityClassObject.getTest() != null) {
				UtilityClassObject.getTest().addScreenCaptureFromBase64String(base64Screenshot, methodName);
			}
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		if (UtilityClassObject.getTest() != null) {
			UtilityClassObject.getTest().log(Status.SKIP, methodName + " ====> SKIPPED <====");
		}
	}

	@Override
	public void onFinish(ISuite suite) {
		if (report != null) {
			report.flush();
		}
	}
}