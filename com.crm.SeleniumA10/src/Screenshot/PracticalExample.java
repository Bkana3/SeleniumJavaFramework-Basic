package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class PracticalExample {
	
	public static void main(String[] args) throws IOException {
		String except_url= "https://demowebshop.tricentis.com/";
		String userName = "shivam_@gmail.com";
		String password = "987456123";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		TakesScreenshot ts=(TakesScreenshot) driver;
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("shivam_@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("987456113");
		driver.findElement(By.id("RememberMe")).click();
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
		String actual_url = driver.getCurrentUrl();
		
		if (except_url.equals(actual_url)) {
			System.out.println("Login is successfully....");
		} else {
			System.out.println("Login is unsuccessfully...");
			File from = ts.getScreenshotAs(OutputType.FILE);
			File to = new File("C:\\Users\\Krishna\\OneDrive\\Pictures\\Screenshots\\verfingpage.jpg");
			FileHandler.copy(from, to);
			
			
		}
	}
}
