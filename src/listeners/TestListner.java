package listeners;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.ExtentTest;
import reports.ExtentManager;

import base.BaseTest;

public class TestListner implements ITestListener {
	
	ExtentReports extent = ExtentManager.getReport();
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		test= extent.createTest(result.getName());
		System.out.println("Test Started : " + result.getName());
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Passed");
		System.out.println("Test Passed :" + result.getName());
	}
	@Override
	public void onTestFailure(ITestResult result) {
		test.fail("Test Failed");
		System.out.println("Test Failed :" + result.getName());
		BaseTest test = (BaseTest) result.getInstance();
		
		try {
			test.takeScreenshot(result.getName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void onFinish(ITestContext context) {
//		System.out.println("Flush Executed");
		extent.flush();
	}

}
