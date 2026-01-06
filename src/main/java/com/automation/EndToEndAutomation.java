package com.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class EndToEndAutomation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//for all element it will wait for 5 sec , applicable globally wherever it try to fail
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		Thread.sleep(2000);
		
		//if we don't want to use indexing for the element having 2 nodes then use--->Parent Child relationship locator
		
		driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();
		driver.findElement(By.cssSelector("[name= 'ctl00$mainContent$chk_friendsandfamily']")).click();
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		driver.findElement(By.id("Div1")).getDomAttribute("style");
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5"))
		//driver.close();	
			
		{
			System.out.println("is enabled");
			Assert.assertTrue(true);
		}
		else {
			Assert.assertFalse(false);
		}
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
	//	driver.findElement(By.id("hrefIncAdt")).click();
		
		// But if I want to click more than 2 times then I need to use loop 
		
		/*int i = 1;
		while(i<5)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
		}*/
		
		int i =0;
		for(i=0;i<4;i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
	//	driver.findElement(By.cssSelector("#ctl00$mainContent$btn_FindFlights")).click();
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		
		
		
		
	}

}
