package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DwsBase {
	static WebDriver driver = null;
	public static void perCondition(String browser) {
		if (browser.equalsIgnoreCase("chrome")) {
			 driver = new ChromeDriver();
		
		}
		else if (browser.equalsIgnoreCase("Edge")) {
			 driver = new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("firefox")) {
			 driver  = new FirefoxDriver();
		}
		else {
			 driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void  login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.className("email")).sendKeys("shivam_@gmail.com");
		driver.findElement(By.className("password")).sendKeys("987456123");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	} 
	
	public static void logout() {
		driver.findElement(By.className("ico-logout")).click();
	}
	
	public static void postCondition() {
		driver.quit();
	}
	
}





















