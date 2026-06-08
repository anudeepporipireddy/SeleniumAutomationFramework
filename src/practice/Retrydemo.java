package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

import retry.RetryAnalyzer;

public class Retrydemo {

	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void loginTest() {
		System.out.println("Executing Login Test");
		Assert.fail();
	}
}
