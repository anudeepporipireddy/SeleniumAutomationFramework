package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver= driver;	
	}
	public void enterUsername(String user) {
		driver.findElement(By.id("username")).sendKeys(user);
	}
		public void enterPassword(String pass) {
		driver.findElement(By.id("password")).sendKeys(pass);
		}
		public void clickLogin() {
		driver.findElement(By.xpath("//button[@id='submit']")).click();
	}
	
	public String getLoginText() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='post-title']"))).getText();
	}
	public String getErrorMessage() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error"))).getText();
	}
}
