package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class learnActionClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("www.amazon.com");
		//create actions class 
		
		Actions a = new Actions(driver);//pass driver to invoke properties of actions class
		//build the string after build we need to execute it through (Perform command)
		
		WebElement move = driver.findElement(By.cssSelector(""));
		
		//write in capital letter in dialogue box
		a.moveToElement(driver.findElement(By.id(""))).click().keyDown(Keys.SHIFT).sendKeys("hello").build().perform();
		
		//to type any word in capital letter eg HELLO --> to right on box(contextClick()) we first need to hower and then click it and write
		
		a.moveToElement(move).contextClick().build().perform();
		
		//Drag and Drop
		
	}

}
