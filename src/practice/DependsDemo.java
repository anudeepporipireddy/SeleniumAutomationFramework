package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsDemo {
	@Test
	public void loginTest() {
		System.out.println("Login test");
		Assert.fail();
	}
	@Test(dependsOnMethods = "loginTest")
	public void searchtest() {
		System.out.println("Search test");
	}

}
