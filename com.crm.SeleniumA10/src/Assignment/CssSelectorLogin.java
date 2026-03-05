package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CssSelectorLogin {
 
	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector(".ico-login")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector(".email")).sendKeys("Bzc@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#Password")).sendKeys("123456789");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#RememberMe")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1000);
		
		driver.close();
	}
}
