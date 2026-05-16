package org.sample;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShot {

	public static void main(String[] args) throws InterruptedException, IOException {

		// webDriver instantiation
		WebDriver driver = new ChromeDriver();

		// launch the url
		driver.get("https://www.facebook.com/login/?locale=en_GB");
		Thread.sleep(3000);

		// maximize window size
		driver.manage().window().maximize();

		TakesScreenshot tk=(TakesScreenshot)driver;
		File source = tk.getScreenshotAs(OutputType.FILE);
		File destination=new File("E:\\eclipse 2026\\SeleniumNew\\screenshot\\Facebook.png");
		FileUtils.copyFile(source, destination);
	
		driver.quit();
}
}