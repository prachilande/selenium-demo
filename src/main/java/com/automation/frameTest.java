package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class frameTest {

	public static void main(String[] args) throws InterruptedException {

		//frames are independent of HTML code . it's a specific container
		
		/*HTML frames allow developers to present documents in multiple views, which may be
		independent windows or subwindows. Multiple views offer developers a way to keep certain
		information visible, while other views are scrolled or replaced. For example, within the same
		window, one frame might display a static banner, the second a navigation menu, and the third
		the main document that can be scrolled through or replaced by navigating in the second frame.*/
		
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://jqueryui.com/droppable/");
		
		Thread.sleep(3000);
		
		// to check if many are present 
		System.out.println(driver.findElement(By.tagName("iframe")).getSize());
		// to switch to frame
		
		driver.switchTo().frame(0);
		
		//now we will use actions class to drag and drop
		
		Actions a = new Actions(driver);
		
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));

		a.dragAndDrop(source, target).build().perform();
		
		//to switch to original window -->defaultContent
		
	driver.switchTo().defaultContent();
		
	}

}
