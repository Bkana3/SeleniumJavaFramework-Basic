package Screenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TwitterProfile {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		LocalDate date = LocalDate.now();
		String time = date.toString().replace(':', '-');
		
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://x.com/?lang=en");
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		driver.findElement(By.xpath("(//div[@dir='ltr'])[9]")).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Phone, email, or username']")));
		driver.findElement(By.xpath("//label[@class='css-175oi2r r-1ets6dv r-z2wwpe r-rs99b7 r-18u37iz']")).sendKeys("krishnabejgamwar17@gmail.com");
		driver.findElement(By.xpath("(//button[@role='button'])[3]")).click();
		
		driver.findElement(By.xpath("//input[@autocapitalize='none']")).sendKeys("@Bejgamwarkana");
		driver.findElement(By.xpath("(//button[@role='button'])[2]")).click();
		
		WebElement pass = driver.findElement(By.xpath("(//input[@autocapitalize='sentences'])[2]"));
		//pass.click();
		pass.sendKeys("Bkana@2003");
		driver.findElement(By.xpath("(//button[@role='button'])[4]")).click();
		
	
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Virat Kohli Fan Club");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='@TeamVirat']")));
		
		driver.findElement(By.xpath("//span[text()='@TeamVirat']")).click();
		//Thread.sleep(2000);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='css-175oi2r r-12181gd r-1pi2tsx r-13qz1uu r-o7ynqc r-6416eg r-1ny4l3l']")));
		driver.findElement(By.xpath("//div[@class='css-175oi2r r-12181gd r-1pi2tsx r-13qz1uu r-o7ynqc r-6416eg r-1ny4l3l']")).click();
		Thread.sleep(2000);
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\Krishna\\OneDrive\\Pictures\\Screenshots\\Profil.jpg");
		FileHandler.copy(from, to);
		driver.close();
		
	}
}
