package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleMap {

	public static void main(String[] args) {
		 
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.google.com/maps");
		
	    driver.findElement(By.xpath("//input[@role='combobox']")).sendKeys("Karve Nagar");
	    
	    driver.findElement(By.className("DgCNMb ")).click();
	}
}
