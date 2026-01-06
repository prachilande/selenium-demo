package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class UpdatedDropdown {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(2000);
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		// driver.findElement(By.id("hrefIncAdt")).click();

		// But if I want to click more than 2 times then I need to use loop

		/*
		 * int i = 1; while(i<5) { driver.findElement(By.id("hrefIncAdt")).click(); i++;
		 * }
		 */

		int i = 0;
		for (i = 0; i < 4; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}

		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

		// If any calendar or etc is disable then check what aatribute is changing and
		// then use loop and check getdomattribute-->retirve static value of HTML
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		driver.findElement(By.id("Div1")).getDomAttribute("style");
		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
		// driver.close();

		{
			System.out.println("is enabled");
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
		}

	}

}
