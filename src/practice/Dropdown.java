package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dropdown");
		WebElement dropdown =driver.findElement(By.id("dropdown"));
		Select select = new Select(dropdown);
//		select.selectByContainsVisibleText("Option 1");
//		select.selectByIndex(1);
		select.selectByValue("1");

	}

}
