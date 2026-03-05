package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FollowUsUsingFindEles {
	public static void main(String[] args) throws InterruptedException {
		String RssEx_url = "https://demowebshop.tricentis.com/news/rss/1";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		List<WebElement> Follow_Us = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
			
	
		for (WebElement webElement : Follow_Us) {
			
			webElement.click();
			//driver.getWindowHandle();
			Thread.sleep(2000);
		
			String Rss_url = driver.getCurrentUrl();
			if (RssEx_url.equals(Rss_url)) {
				driver.navigate().back();
			}
			
		}
		
		driver.close();
		
	}
}
