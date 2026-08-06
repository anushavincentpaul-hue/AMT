package com.crm.AddressManagementTool.GenericLibrary;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.TemplateRuntime;

import org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument.Import;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.devtools.v146.page.model.Screenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.ReporterConfigurable;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplimentation extends BaseClass implements ITestListener

{
	ExtentReports er;
	ExtentTest test;
	JavaUtility jutil = new JavaUtility();
	@Override
	public void onTestStart(ITestResult result) {
		String name = result.getName();
		test = er.createTest(name);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS,  methodname+ "testscript passed");
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		String name = result.getName();
		TakesScreenshot t = (TakesScreenshot)getDriver();
		
		
		String dateandtimestamp=jutil.getDateAndTime("hh-mm dd-MM-yy");
		File src = t.getScreenshotAs(OutputType.FILE);
		File dst = new File("./Screenshots/" +name+ " " +dateandtimestamp+ ".png");
		try {
			Files.copy(src, dst);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String methodname = result.getName();
		test.log(Status.PASS,  methodname+ "testscript failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS,  methodname+ "testscript skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		String dateandtimestamp=jutil.getDateAndTime("hh-mm dd-MM-yy");
		ExtentSparkReporter esp = new ExtentSparkReporter("./ExtentReports/report"+dateandtimestamp+ ".html");
		esp.config().setDocumentTitle("Address management tool report");
		esp.config().setReportName("Execution logs");
		esp.config().setTheme(Theme.DARK);
		
		er = new ExtentReports();
		er.attachReporter(esp);
		er.setSystemInfo("TestEngineer", "Anusha NS");
		er.setSystemInfo("url", "http://localhost:8888");
		er.setSystemInfo("OS", "windows");
		er.setSystemInfo("browser", "chrome");
		er.setSystemInfo("configuration", "64 bit");
		er.setSystemInfo("Build details", "12.1.5");
	}

	@Override
	public void onFinish(ITestContext context) {
	er.flush();
	}
	
}
