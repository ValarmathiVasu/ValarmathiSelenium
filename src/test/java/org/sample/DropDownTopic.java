package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTopic {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	//Single DropDown
		
		Thread.sleep(3000);
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s=new Select(dropdown);
		if(s.isMultiple()) {
			System.out.println("Able to select multiple Option");
		}else {
			System.out.println("Able to select only one Option");
		}
	s.selectByIndex(2);
	s.selectByValue("search-alias=fashion");
	s.selectByVisibleText("Amazon Pharmacy"); 
	
	}
}
