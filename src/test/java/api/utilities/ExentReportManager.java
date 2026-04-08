package api.utilities;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class ExentReportManager implements ITestListener {

	public static ExtentSparkReporter sparkReporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	// public static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	String repName;

	// Generate timestamp
	public String getTimeStamp() {

		// SimpleDateFormat df= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss"); Date dt=new
		// Date(); String currentdatetimesstamp=df.format(dt);

		return new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	}

	@Override
	public void onStart(ITestContext textContext) {

		String timeStamp = getTimeStamp();
		repName = "Test-Report-" + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);
		sparkReporter.config().setDocumentTitle("Demo Automation Report ");
		sparkReporter.config().setReportName("Basic Testing");
		sparkReporter.config().setTheme(Theme.STANDARD);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "Demo");
		extent.setSystemInfo("module", "Login");
		extent.setSystemInfo("subModule", "Register");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Envirnonment", "QA");

		String os = textContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System ", os);

		String br = textContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Operating System ", br);

		List<String> includedGroups = textContext.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
			System.out.println("=== Extent Report Started ===");
		}
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName() + "got Successfully Executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName() + "got Failed");
		test.log(Status.INFO, result.getThrowable().getMessage());

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName() + "got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
	
	 @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	        System.out.println("=== Extent Report Generated ===");
	    }

}
