package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LocatorsRegister {
	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		String except_url = "https://demowebshop.tricentis.com/";
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		String current_url = driver.getCurrentUrl();
		
		if (current_url.equals(except_url)) {
			System.out.println("I am in the DES page");
			
			driver.findElement(By.className("ico-register")).click();
			
			Thread.sleep(1000);
			
			driver.findElement(By.id("gender-male")).click();
			
			Thread.sleep(1000);
			
			WebElement Search_box = driver.findElement(By.id("FirstName"));
			
			 Search_box.sendKeys("Krishna");
			 Thread.sleep(1000);
			 
			 driver.findElement(By.id("LastName")).sendKeys("Bejgamwar");
			 Thread.sleep(1000);
			 
			 driver.findElement(By.id("Email")).sendKeys("Bzc@gmail.com");
			 Thread.sleep(1000);
			 
			 driver.findElement(By.id("Password")).sendKeys("123456789");
			 Thread.sleep(1000);
			 
			 driver.findElement(By.id("ConfirmPassword")).sendKeys("123456789");
			 Thread.sleep(1000);
			 
			 driver.findElement(By.id("register-button")).click();
			 
			 Thread.sleep(4000);
		
		} else {
			System.out.println("I am in the DES page");
		}
		
		driver.close();		
	}
}










