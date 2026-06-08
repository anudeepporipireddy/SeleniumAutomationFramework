package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionscls {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		Actions action = new Actions(driver);
		WebElement button =driver.findElement(By.id("doubleClickBtn"));
		WebElement button1 = driver.findElement(By.id("rightClickBtn"));
		Thread.sleep(3000);
		action.contextClick(button).perform();
		action.contextClick(button1).perform();
		
	}

}
