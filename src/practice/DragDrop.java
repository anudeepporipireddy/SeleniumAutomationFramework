package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
     WebDriver driver = new ChromeDriver();
     driver.get("https://demoqa.com/droppable");
     Thread.sleep(3000);
     Actions act = new Actions(driver);
     WebElement source= driver.findElement(By.id("draggable"));
     WebElement target = driver.findElement(By.id("droppable"));
     act.dragAndDrop(source, target).perform();
	}
}
