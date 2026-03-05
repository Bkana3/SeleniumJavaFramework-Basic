package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11 {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dream11.com/");
		Thread.sleep(2000);
		//driver.switchTo().frame(0);								//it is faster
		//driver.switchTo().frame("send-sms-iframe");                 // it is slower than id.
		
		
		WebElement phone = driver.findElement(By.xpath("//iframe[@title=\"Iframe Example\"]"));
		driver.switchTo().frame(phone);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#regEmail")).sendKeys("7482431663");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		//driver.switchTo().defaultContent();
		driver.findElement(By.id("hamburger")).click();
		
		
	}
}
