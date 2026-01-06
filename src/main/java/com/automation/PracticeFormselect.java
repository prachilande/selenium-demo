package com.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeFormselect {

	public static void main(String[] args) {
    
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		driver.findElement(By.name("name")).sendKeys("Rahul");
		driver.findElement(By.name("email")).sendKeys("rahulacademy@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("1234");
		driver.findElement(By.id("exampleCheck1")).click();
	WebElement dropdown =  driver.findElement(By.id("exampleFormControlSelect1"));

       Select select = new Select(dropdown);
       
       select.selectByVisibleText("Female");
       
       driver.findElement(By.id("inlineRadio2")).click();
       driver.findElement(By.name("bday")).sendKeys("27-12-2025");
       driver.findElement(By.cssSelector(".btn-success")).click();
       System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
       
		/*List<WebElement> options = driver.findElements(By.id("exampleFormControlSelect1"));
        for(WebElement option :options) {
        	if(option.getText().equals("Female"))
        	{
        		option.click();
        		break;*/
        	}
        	
        	
        
				
	

}
