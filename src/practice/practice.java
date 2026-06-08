package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("student");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Password123");
		driver.findElement(By.id("submit")).click();
		String str = driver.findElement(By.className("post-title")).getText();
		if(str.equals("Logged In Successfully")) {
			System.out.println("Test Passed");
		
		} 
		else {
			System.out.println("Test Failed");
		}
	}

}
