package com.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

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
		
		//Click on each link and check if pages are opening
		
		
		
		
		
		
	}

}
