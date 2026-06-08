package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Mouseactions {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/tool-tips");
		Actions action = new Actions(driver);
		WebElement button = driver.findElement(By.id("toolTipButton"));
		Thread.sleep(3000);
		action.moveToElement(button).perform();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement tooltip = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("tooltip-inner")));
		System.out.println(tooltip);
	}

}
