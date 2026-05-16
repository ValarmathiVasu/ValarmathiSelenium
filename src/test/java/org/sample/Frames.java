package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
 public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/test/guru99home/");
	driver.manage().window().maximize();
	//To switch into the frame
	driver.switchTo().frame("a077aa5e");
	//Frames
	WebElement image = driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
	image.click();
	
}
}
