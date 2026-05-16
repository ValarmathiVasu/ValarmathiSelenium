package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverActions {

		public static void main(String[] args) throws InterruptedException {

			// webDriver instantiation
			WebDriver driver = new ChromeDriver();

			// launch the url
			driver.get("https://greenstech.in/selenium-course-content.html");
			Thread.sleep(3000);

			// maximize window size
			driver.manage().window().maximize();
			
			WebElement Courses = driver.findElement(By.xpath("//div[text()='Courses ']"));
			Actions a=new Actions(driver);
			a.moveToElement(Courses).perform();
			WebElement software = driver.findElement(By.xpath("//span[text()='Software Testing (12)']"));
			a.moveToElement(software).perform();
			
			driver.quit();	
		}
	}