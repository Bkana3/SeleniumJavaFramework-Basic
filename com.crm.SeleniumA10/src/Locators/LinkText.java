package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LinkText {
	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(2000);
		
		driver.close();
	}
}
