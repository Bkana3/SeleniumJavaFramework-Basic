package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsRadio {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		 driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
//		driver.findElement(By.cssSelector("#pollanswers-1")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("#pollanswers-2")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("#pollanswers-3")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("#pollanswers-4")).click();
//		Thread.sleep(2000);
		
		//By using common attribute
		
//		List <WebElement> community_poll = driver.findElements(By.xpath("//input[@name='pollanswers-1']"));
//		
//		for (WebElement web : community_poll) {
//			web.click();
//			Thread.sleep(2000);
//		}
		
		
		//By using traversing from the common parent Element to child Element 
		
		List <WebElement> community_poll = driver.findElements(By.xpath("//ul[@class='poll-options']/li/input"));
		
		for (WebElement web : community_poll) {
			web.click();
			Thread.sleep(2000);
		}
		
		driver.close();
	}
}




























