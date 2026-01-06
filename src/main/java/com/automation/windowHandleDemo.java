package com.automation;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandleDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.cssSelector("a[class='blinkingText']")).click();
		
		//here we use window handles for 2 screen to handle
		
		 Set<String> windows = driver.getWindowHandles(); //  as it is 2 so we use set of string ...Parent[id] child[id] set is a data type
         
		 //Now we will use iterator to switch from parent to child by default it will be outside
		 
		Iterator<String> it =  windows.iterator();
		String parentid = it.next();// first switch from default to parent [0]
		String childid = it.next(); // switch from parent to child[1]
		
		driver.switchTo().window(childid);
		
		System.out.println(driver.findElement(By.cssSelector("p[class='im-para red']")).getText());
		
		driver.findElement(By.cssSelector("p[class='im-para red']")).getText();
		String emailid = driver.findElement(By.cssSelector("p[class='im-para red']")).getText().split("at")[1].trim().split(" ")[0];	

		//need to switch to parent screen
		driver.switchTo().window(parentid);
		driver.findElement(By.id("username")).sendKeys(emailid);

	}

}
