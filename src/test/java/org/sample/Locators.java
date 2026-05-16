package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {

		// webDriver instantiation
		WebDriver driver = new ChromeDriver();

		// launch the url
		driver.get("https://www.amazon.com/");
		Thread.sleep(3000);

		// maximize window size
		driver.manage().window().maximize();
		
		// Amazon
		WebElement textBox = driver.findElement(By.id("twotabsearchtextbox"));
		textBox.sendKeys("iphone17");
		WebElement searchBox = driver.findElement(By.id("nav-search-submit-button"));
		searchBox.click();
		
		driver.quit();
	}
}