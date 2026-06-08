package practice;

import org.testng.annotations.Test;

public class Invocationdemo {
	
	@Test(invocationCount = 5)
	public void loginTest() {
		System.out.println("Login Test");
	}

}
