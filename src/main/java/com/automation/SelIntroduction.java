package com.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SelIntroduction  {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\chromedriver.exe");
				//Invoking Browser
				//To run on Chrome-- ChromeDriver --Methods close
				//Firefox - FirefoxDriver --Methods close
				//Web driver get close
				// WebDriver(Interface) methods + class methods 
				
				// chromedriver.exe -->Invoke chrome driver as directly it's restricted here code will interpret by .exe file the  access go to chrome browser
				//Step to invoke chrome driver
      System.setProperty("webdriver.chrome.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
	
		//firefox launch
        //geckodriver
        //webdriver.gecko.driver
        
//        System.setProperty("webdriver.gecko.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\geckodriver.exe");
//         WebDriver driver = new FirefoxDriver();
//        
         
         //Microsoft edge launch
         //msedgedriver
         //System.setProperty("webdriver.msedge.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\msegdedrive.exe");
        // Webdriver driver = new EdgeDriver();
         
         
         
         
		driver.get("http://www.rahulshettyacademy.com");
		System.out.println((driver.getTitle()));
		System.out.println(driver.getCurrentUrl());
		//driver.close();
		driver.quit();

		
		
	}

}
