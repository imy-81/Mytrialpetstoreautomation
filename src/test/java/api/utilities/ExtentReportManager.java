package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	 private static ExtentReports extent;
	    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	    public static ExtentReports createInstance() {
	        if (extent == null) {
	            String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	            String reportName = "Test-Report-" + timestamp + ".html";

	            ExtentSparkReporter spark = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + reportName);
	            spark.config().setTheme(Theme.STANDARD);
	            spark.config().setDocumentTitle("Restassuredautomation");
	            spark.config().setReportName("Mytrialpetstore");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);
	            extent.setSystemInfo("Tester", "imy");
	            extent.setSystemInfo("Environment", "QA");
	            extent.setSystemInfo("Browser", "Chrome");
	            extent.setSystemInfo("User", "imyisac");
	        }
	        return extent;
	    }

	
	    public void onStart(ITestContext context) {
	        createInstance();
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
	        test.set(extentTest);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test.get().pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        test.get().fail(result.getThrowable());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test.get().skip(result.getThrowable());
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        if (extent != null) {
	            extent.flush();
	        }
	    }
	}




