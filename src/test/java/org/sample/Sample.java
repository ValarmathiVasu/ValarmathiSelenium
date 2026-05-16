package org.sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {
	
	public static void main(String[] args) throws InterruptedException {

		// webDriver instantiation

		WebDriver driver = new ChromeDriver();

		// launch the url

		driver.get("https://www.facebook.com/login/?locale=en_GB");
		Thread.sleep(3000);

		// maximize window size

		driver.manage().window().maximize();

		// get the title
		
		String title = driver.getTitle();
		System.out.println(title);
		
		// get current url
		
		String currentUrl = driver.getCurrentUrl(); 
	    System.out.println(currentUrl);
	    
	    // Close the browser
	    
	    driver.quit();

}
}
