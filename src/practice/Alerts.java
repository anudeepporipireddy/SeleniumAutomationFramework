package practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts?utm_source=chatgpt.com");
//		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
//		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alert alert = driver.switchTo().alert();
//		alert.accept();
//		alert.dismiss();
		alert.sendKeys("Bittu");
		Thread.sleep(10);
		alert.accept();
//		alert.getText();
	}

}
