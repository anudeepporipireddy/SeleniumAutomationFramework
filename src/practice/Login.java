package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Login {

	WebDriver driver;
	@BeforeMethod 
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@Test
	public void login() {
		SoftAssert soft = new SoftAssert();
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("student", Keys.TAB, "Password123");
	driver.findElement(By.xpath("//button[@id='submit']")).click();
	String title = driver.getTitle();
	soft.assertTrue(title.contains("No"), "Validation Failed");
//	String text = driver.findElement(By.xpath("//h1[@class='post-title']")).getText();
//	soft.assertEquals(text, "Logged In Successfully");
//	System.out.println("Test Passed");
    soft.assertAll();
	
	}
	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}
