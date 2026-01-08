package api.utilities;


import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class TestListeners implements ITestListener{
	
	ExtentReports extent = ExtentManager.getExtentReport();
	ExtentTest Test;
	
	@Override
	public void onTestStart(ITestResult Result) {
		
		Test=extent.createTest(Result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult Result) {
		
		Test.pass("Test Passed");
	}
	
	@Override
	public void onTestFailure(ITestResult Result) {
		Test.fail(Result.getThrowable());
	}
	
	@Override
	public void onTestSkipped(ITestResult Result) {
		Test.skip("Test Skipped");
	}
	
	@Override
	public void onFinish(ITestContext context) {

		extent.flush();
	}
}
