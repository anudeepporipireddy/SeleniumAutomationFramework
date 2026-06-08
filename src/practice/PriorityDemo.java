package practice;

import org.testng.annotations.Test;

public class PriorityDemo {

	@Test(priority = 1)
	public void loginTest() {
		System.out.println("Login test");
	}
	@Test(priority = 2)
	public void searchTest() {
		System.out.println("Search test");
	}
	@Test(priority = 3)
	public void checkouttest() {
		System.out.println("Checkout Test");
	}

	}
