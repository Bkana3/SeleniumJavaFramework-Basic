package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriRegistered {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
		Thread.sleep(1000);
		driver.findElement(By.id("name")).sendKeys("krishna");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("Bejgamwarkrishna2003@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("krishna");
		Thread.sleep(1000);
		driver.findElement(By.id("mobile")).sendKeys("5897643581");
		Thread.sleep(1000);
		driver.findElement(By.className("main-3")).click();
		WebElement wordFile = driver.findElement(By.xpath("//input[@type='file']"));
		
		wordFile.sendKeys("D:\\SeleniumFiles\\Articles.docx");
		Thread.sleep(1000);
		//driver.findElement(By.xpath("//i[@class=\"ico resman-icon resman-icon-check-box\"]")).click();
		driver.findElement(By.cssSelector(".ico.resman-icon.resman-icon-check-box")).click();
		Thread.sleep(1000);
		
		driver.close();
		
		
	}
}
