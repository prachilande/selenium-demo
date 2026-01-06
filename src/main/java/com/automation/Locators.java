package com.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {

		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//for all element it will wait for 5 sec , applicable globally wherever it try to fail
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");//go to block and enter text
		driver.findElement(By.name("inputPassword")).sendKeys("123");//to type anything use send key
		//class="submit signInBtn" --> space means there are 2 classes
		
		driver.findElement(By.className("signInBtn")).click();
		
		//css selector
		//--> tagname[attribute='value] , id-->tagname#id , classname--> tagname.classname
		// to check if locator is multiple or not
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());///org.openqa.selenium.NoSuchElementException:here error will come because we are directly checking error which is not yet diplayed on screen
		driver.findElement(By.linkText("Forgot your password?")).click();
		
		Thread.sleep(2000);//2sec to wait for page to load something to get in stable state
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("Jonh@123");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).clear(); //to earse what is written use clear() method
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("John@gmail.com");// this is called indexing if there are multiple element matching
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9123435678");//parent to child absolute xpath
		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());// css selector from parent to child 
        
        
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]"));//Here--> we are going from parent to child class and for class we use tag with index
		Thread.sleep(2000);//2sec to wait for page to load something to get in stable state

		driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");//use for partial text using(*)
		driver.findElement(By.xpath("//button[@class= 'go-to-login-btn']")).click();
		Thread.sleep(3000);
		//here below we are using partial expression for xpath if we are using partial text where there are 2 classes
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
		
	}

}
