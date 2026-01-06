package com.automation;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/");
		String act_title=driver.getTitle();
		if(act_title.equals("DEMOQA"))
		{
			System.out.println("Test passed");
		}else
		{
			System.out.println("Test failed");
		}
		Thread.sleep(500);
		driver.close();
		}
		
	
	

}
