package org.sample;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RobotActions {

	public static void main(String[] args) throws InterruptedException, AWTException {

		// webDriver instantiation
		WebDriver driver = new ChromeDriver();

		// launch the url
		driver.get("https://omrbranch.com/");
		Thread.sleep(3000);

		// maximize window size
		driver.manage().window().maximize();
		
		WebElement username = driver.findElement(By.id("email"));
		Actions a=new Actions(driver);
		
		a.sendKeys(username, "greens").perform();
		a.doubleClick(username).perform();
		a.contextClick(username).perform();
		
		Robot r=new Robot();
		for(int i =1; i <=4; i++){
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
		}
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		
	
	}
	
}