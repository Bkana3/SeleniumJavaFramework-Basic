package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class webpagescreenshot {
	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
				//take the screenshot of webpage
//		TakesScreenshot ts =(TakesScreenshot) driver;
//		File from = ts.getScreenshotAs(OutputType.FILE);
//		File to = new File("C:\\Users\\Krishna\\OneDrive\\Pictures\\Screenshots\\dwspage.png");
//		FileHandler.copy(from, to);
				
				//take the screenshot of webIcon
		WebElement webIcon = driver.findElement(By.className("header-logo"));
		File from = webIcon.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\Krishna\\OneDrive\\Pictures\\Screenshots\\webIcon.png");
		FileHandler.copy(from, to);
		
		driver.close();
	}
}
