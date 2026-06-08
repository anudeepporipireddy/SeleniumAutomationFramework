package practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovidercls {

		// TODO Auto-generated method stub
	@DataProvider(name = "logindata")
	
	public Object[][] data() {
		return new Object[][] {
			
			{"student", "Password123"},
			{"wrong", "wrong"}
		};
		
	}
	@Test(dataProvider = "logindata")
	public void logintest(String username, String password) {
		System.out.println(username);
		System.out.println(password);
	}
}
		
