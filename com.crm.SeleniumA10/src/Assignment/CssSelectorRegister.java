package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CssSelectorRegister {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector(".ico-register")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#gender-male")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#FirstName")).sendKeys("ABCD");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#LastName")).sendKeys("Patil");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#Email")).sendKeys("ABC@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#Password")).sendKeys("12345678");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#ConfirmPassword")).sendKeys("12345678");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#register-button")).click();
		Thread.sleep(1000);
		
		driver.close();
	}
}























