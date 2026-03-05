package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Locators_Example {
	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(2000);
		
		//driver.findElement(By.id("FirstName")).sendKeys("ji");
		
		
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.className("ico-cart")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.className("ico-wishlist")).click();
		Thread.sleep(2000);
		
		
		driver.quit();
	}
}
