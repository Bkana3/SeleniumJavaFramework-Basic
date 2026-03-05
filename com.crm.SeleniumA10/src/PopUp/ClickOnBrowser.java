package PopUp;

import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickOnBrowser {
		public static void main(String[] args) throws InterruptedException {
			
			    String facebook_url = "https://www.facebook.com/nopCommerce";
			    String youtube_url = "https://www.youtube.com/user/nopCommerce";
			    String twitter_url = "https://x.com/nopCommerce";
			    String rss_url = "https://demowebshop.tricentis.com/news/rss/1";
			    String google_url = "https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";

			    
			    WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				Thread.sleep(1000);
				driver.get("https://demowebshop.tricentis.com/");
				String parent = driver.getWindowHandle();
				System.out.println(parent);
				Thread.sleep(2000);
				Actions act = new Actions(driver);
				act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
				Thread.sleep(1000);
				List<WebElement> ecommerce = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
			    for(WebElement web:ecommerce){
				String actual_url = driver.getCurrentUrl();
				if(rss_url.equals(actual_url)) {
					driver.navigate().back();
				}
				String actual_url1 = driver.getCurrentUrl();
				if(youtube_url.equals(actual_url1)) {
					driver.navigate().back();
					driver.getWindowHandle();
				}
				web.click();
				Thread.sleep(2000);
				
				
		  }
			    driver.close();
		}	    

}
