package base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import factory.Driverfactory;
import utils.ConfigReader;


public class BaseTest {
	
	protected WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void setup(String browser) throws IOException {
		ConfigReader.loadproperties();
//		String browser = ConfigReader.getproperty("browser");
		String headless = ConfigReader.getproperty("headless");
		ChromeOptions options = new ChromeOptions();
		if(headless.equalsIgnoreCase("false")) {
			options.addArguments("--headless=new");
		}
		if(browser.equalsIgnoreCase("chrome")) {
			Driverfactory.setDriver(new ChromeDriver(options));
		}
		
		else if (browser.equalsIgnoreCase("edge")) {
			Driverfactory.setDriver(new EdgeDriver());
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			Driverfactory.setDriver(new FirefoxDriver());
		}
		Driverfactory.getDriver().get(ConfigReader.getproperty("url"));	
	}
	public void takeScreenshot(String testName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) Driverfactory.getDriver();
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File("Screenshots/" + testName + ".png");
		Files.copy(source.toPath(), destination.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
	}
	@AfterMethod
	public void teardown() {
		Driverfactory.getDriver().quit();
	}

}
	