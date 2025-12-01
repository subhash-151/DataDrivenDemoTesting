package com.travel.utilities;

import java.io.IOException;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.travel.testcase.BaseClass;

public class ExtentReportWithListener extends BaseClass implements ITestListener {
	public  ExtentSparkReporter createReport;
	public ExtentReports addTest;
	public ExtentTest addlog;

	public void projectReport()

	{
		createReport = new ExtentSparkReporter("newProjectReport.html");
		addTest = new ExtentReports();
		addTest.attachReporter(createReport);
        //set environment
        addTest.setSystemInfo("operating system", "window");
		addTest.setSystemInfo("Browser", "Chrome");
		addTest.setSystemInfo("Browser version", "122.34.34.67");
		addTest.setSystemInfo("Environment", "QA");
		addTest.setSystemInfo("User Name", "Subhash");
		addTest.setSystemInfo("operating system", "window");
		addTest.setSystemInfo("Tested By", "Subhash");
         //set configuration
        createReport.config().setReportName("DemoProject");
		createReport.config().setDocumentTitle("New Project");
		createReport.config().setTheme(Theme.DARK);
     }

    public void onStart(ITestContext result) 
	{
        projectReport();
	}
    
    public void onTestFailure(ITestResult result)
	{
		try {
			screenshot();
		} catch (IOException e) {

          System.out.println("exception successfully handled");
			e.printStackTrace();
		}
		String path="C:\\Users\\Subhash Kumar\\TechXeeria\\travel\\Screenshots\\sby.png";
		addlog=addTest.createTest(result.getName());
		addlog.log(Status.FAIL, MarkupHelper.createLabel("my fail test case", ExtentColor.RED));
		addlog.fail("myfailTestCase"+addlog.addScreenCaptureFromPath(path));
	}

	public void onTestSuccess(ITestResult result)
	{
		addlog=addTest.createTest(result.getName());
		addlog.log(Status.PASS, MarkupHelper.createLabel("my pass test case", ExtentColor.GREEN));
    }
    public void onTestSkipped(ITestResult result)
	{
		addlog=addTest.createTest(result.getName());
		addlog.log(Status.SKIP, MarkupHelper.createLabel("my skip test case", ExtentColor.YELLOW));
	}
    public void onFinish(ITestContext result)
	{
        addTest.flush();
	}
}
