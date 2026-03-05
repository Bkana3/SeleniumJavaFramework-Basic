package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RadioClickUsingFirstEle {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		List<WebElement> register = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		
		for (WebElement webElement : register) {
			webElement.click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
		driver.close();
		
	}
}
