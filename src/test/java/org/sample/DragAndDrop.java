package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) throws InterruptedException {

		// webDriver instantiation

		WebDriver driver = new ChromeDriver();

		// launch the url

		driver.get("https://demo.guru99.com/test/drag_drop.html");
		Thread.sleep(3000);

		// maximize window size

		driver.manage().window().maximize();
		
		WebElement source = driver.findElement(By.xpath("//a[text()=' 5000 ']"));
		WebElement destination = driver.findElement(By.xpath("(//li[@class='placeholder'])[2]"));
		Actions a=new Actions(driver);
		a.dragAndDrop(source, destination).perform();		
		
	}
}