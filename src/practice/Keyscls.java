package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyscls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		WebElement username =driver.findElement(By.id("userName"));
		username.sendKeys("Anudeep");
		username.sendKeys(Keys.CONTROL + "a");
		username.sendKeys(Keys.CONTROL + "c");
		username.sendKeys(Keys.TAB);
		driver.switchTo().activeElement().sendKeys(Keys.CONTROL + "v");
		
		
		
//		WebElement box = driver.findElement(By.id("userName"));
//		box.click();
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.SHIFT).sendKeys("anudeepporipireddy@gmail.com").keyUp(Keys.SHIFT).perform();

	}

}
