package StyleSeat;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	static ChromeDriver driver = null;
	public static void perCondition() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.styleseat.com/m/");
	}
	
	public static void login() {
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys("shivam_@gmail.com");
//		driver.findElement(By.name("Password")).sendKeys("987456123");
//		driver.findElement(By.id("RememberMe")).click();
//		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	}
	
	public static void hamburger() {
		
	}
	
	public static void logout() {
		
//		driver.findElement(By.className("ico-logout")).click();
	}
	
	public static void postCondition() {
		driver.close();
	}
}
