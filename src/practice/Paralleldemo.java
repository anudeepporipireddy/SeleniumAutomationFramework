package practice;

import org.testng.annotations.Test;

public class Paralleldemo {
	
	@Test
	public void loginTest() {
		System.out.println("Login : " + Thread.currentThread().getId() );
	}
	@Test
	public void searchTest() {
		System.out.println("Search : " + Thread.currentThread().getId() );
	}
	@Test
	public void checkoutTest() {
		System.out.println("Checkout : " + Thread.currentThread().getId() );
	}

}
