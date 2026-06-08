package factory;

import org.openqa.selenium.WebDriver;

public class Driverfactory {

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	
	public static void setDriver(WebDriver driverInstance) {
		driver.set(driverInstance);
	}
	public static WebDriver getDriver() {
		return driver.get();
	}
}
