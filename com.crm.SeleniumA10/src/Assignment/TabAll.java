package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TabAll {
public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		List<WebElement> top = driver.findElements(By.xpath("//ul[@class=\"top-menu\"]/li/a"));
		
		for (WebElement web : top) {
			Actions act = new Actions(driver);
			//web.click();
			//act.keyDown(Keys.SHIFT).click(web).perform();
			act.keyDown(Keys.CONTROL).click(web).perform();
			Thread.sleep(1000);
		}
	}
}