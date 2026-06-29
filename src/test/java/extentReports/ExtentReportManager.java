package extentReports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager  implements ITestListener{

	
	
	public ExtentSparkReporter extentSparkReporter;
	public ExtentReports   extentReports;
	public ExtentTest test;
	
	 public  void onStart(ITestContext context) {
		    
		 extentSparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\myReport.html");
		 extentSparkReporter.config().setDocumentTitle("Automation Report");
		 extentSparkReporter.config().setReportName("Functional Testing");
		 extentSparkReporter.config().setTheme(Theme.DARK);
		 
		 
		 extentReports= new ExtentReports();
		 extentReports.attachReporter(extentSparkReporter);
		 extentReports.setSystemInfo("Computer Name", "localhost");
		 extentReports.setSystemInfo("Environment", "QA");
		 extentReports.setSystemInfo("TesterName", "Sunil");
		 extentReports.setSystemInfo("os", "windowa10");
		 extentReports.setSystemInfo("BrowserNAME", "Chrome");
		 
		  }
	 
	 
	 public void onTestSuccess(ITestResult result) {
		    test = extentReports.createTest(result.getName());
		    test.log(Status.PASS, "Test case PASSED is : "+ result.getName());
		    
		  }
	 
	 public void onTestFailure(ITestResult result) {
		    test = extentReports.createTest(result.getName());
		    test.log(Status.FAIL, "Test case FAILED is : "+ result.getName());
		    test.log(Status.FAIL, "Test case FAILED is : "+ result.getName());

		    
		  }
	 
	 public void onTestSkipped(ITestResult result) {
		  test = extentReports.createTest(result.getName());
		    test.log(Status.SKIP, "Test case PASSED is : "+ result.getName());
		    
		  }
	 
	public void onFinish(ITestContext context) {
		extentReports.flush();
	}


	
}
