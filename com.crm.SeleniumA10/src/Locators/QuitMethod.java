package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitMethod {
	
	public static void main(String[] args) throws InterruptedException {
		String Except_url = "https://demowebshop.tricentis.com/news/rss/1";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		List<WebElement> ecomerce = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));	
		
		for (WebElement web : ecomerce) {
			web.click();
			Thread.sleep(2000);
			String actual_url = driver.getCurrentUrl();
			if (Except_url.equals(actual_url)) {
				driver.navigate().back();
				
			}
		}
		
		driver.quit();
		
	}
}
