package com.automation;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scopeImp {

	public static void main(String[] args) {

		//Give me the count of links on the page
		
		WebDriver driver = new ChromeDriver();
		
		
		// Give me the count of link on the web page
		
		//a 
         
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//System.out.println(sum.size());
		
		// only to target footer and take total length of link present and not on whole web page 
		
		WebElement footer = driver.findElement(By.id("gf-BIG"));// limiting webdriver scope
		 
		System.out.println(footer.findElements(By.tagName("a")).size());
	
	     
		// link count of only first column-- here we have to go from parent to child
		
		WebElement footersection = driver.findElement(By.xpath("//div/table/tbody/tr/td[1]/ul"));
		
		System.out.println(footersection.findElements(By.tagName("a")).size());
		
		//Click on each link and check if pages are opening--> Tell interview about this how code has been optimize where it was taking 10min now it took 1min 
		//instead of navigate back we used loop
		
		for(int i =1;i<footersection.findElements(By.tagName("a")).size();i++)      // multiple links
		{
		//Keys.chord() is a Selenium method that combines multiple key presses into a single string so they can be sent together. For example:	
			
			 String clickcolumn = Keys.chord(Keys.CONTROL,Keys.ENTER);
			 
			 footersection.findElements(By.tagName("a")).get(i).sendKeys(clickcolumn); // will go to link after loop and click on link
		}
		
		//Open the tabs
		
		 Set<String> xyz = driver.getWindowHandles();
		Iterator<String> it =xyz.iterator();
		 
		while(it.hasNext()) {
			
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		
		
		
		
	}

}
