package com.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {

		String name = "rahul";
		System.setProperty("webdriver.chrome.driver","C:\\Users\\pracland\\eclipse-workspace\\ProjectWorkspace\\com.automation\\driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//for all element it will wait for 5 sec , applicable globally wherever it try to fail
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);//go to block and enter text
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");//to type anything use send key
		//class="submit signInBtn" --> space means there are 2 classes
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);		
		System.out.println(driver.findElement(By.tagName("p")).getText());
		//Assert.assertEqual-->to compare Actual & Expected Output
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
        Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello"+" " +name +",") ;//css from parent to child
       // driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        driver.close();
	}
	
//	public void password(WebDriver driver) throws InterruptedException {
//		driver.get("https://rahulshettyacademy.com/locatorspractice/");
//		driver.findElement(By.linkText("Forgot your password?")).click();
//		Thread.sleep(2000);		
//		driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
//		String password =driver.findElement(By.cssSelector("form p")).getText();// css selector from parent to child 
//		//Please use temporary password 'rahulshettyacademy' to Login.
//        String[] passwordreset = password.split("'");
//        String passwordreset1 = passwordreset[1].split("'")[0];
//
//        
//		
//		
//	}
	
	

}
