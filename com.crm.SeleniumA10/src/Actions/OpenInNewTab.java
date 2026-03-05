package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenInNewTab {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
//		WebElement books = driver.findElement(By.xpath("//a[contains(text(), 'Books')]"));
//		act.keyDown(Keys.CONTROL).click(books).perform();                                      //open in same tab
		
//		WebElement digital = driver.findElement(By.xpath("//a[contains(text(), 'Digital downloads')]"));
//		act.keyDown(Keys.SHIFT).click(digital).perform();										//open in new browser
		
		
	
//		act.keyDown(Keys.TAB).perform();
//		Thread.sleep(2000);
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
//		act.keyDown(Keys.TAB).perform();
//		//Thread.sleep(2000);
//		act.keyDown(Keys.TAB).sendKeys("laptop").perform();
		
		WebElement search = driver.findElement(By.id("small-searchterms"));
		act.keyDown(Keys.TAB).sendKeys(search, "laptops").perform();
		
		
	}
}


















