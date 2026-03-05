package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocatorsLogin {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("Email")).sendKeys("Bzc@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.name("Password")).sendKeys("123456789");
		Thread.sleep(1000);
		
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(1000);
		
		//driver.findElement(By.className("login-button")).click();
		driver.findElement(By.cssSelector("input[value=\'Log in\']")).click();
		
		Thread.sleep(1000);
		//driver.findElement(By.tagName("input")).click();
		
		driver.close();
	}
}










