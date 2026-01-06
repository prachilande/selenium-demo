package com.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowActivities {

	public static void main(String[] args) throws InterruptedException {

//-->even if we don't give this selenium has new feature where we can eliminate this line and then seleniumManager can search for chrome driver	//	System.setProperty("webdriver.chrome.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.google.com/");
		driver.navigate().to("https://rahulshettyacademy.com/");
		Thread.sleep(2000);
		driver.navigate().back();
		driver.navigate().forward();
		
	}

}
