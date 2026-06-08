package practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/windows");
		String parent = driver.getWindowHandle();
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> windows = driver.getWindowHandles();
		for(String window : windows) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
			}
		}
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		
		

	}

}
