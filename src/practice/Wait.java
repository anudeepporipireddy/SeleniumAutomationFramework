package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://www.google.com/");
driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("Selenium",Keys.ENTER);
//WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value='Google Search'])[1]"))).click();

	}

}
