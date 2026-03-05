package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GiftsCardsFill {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	    driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		WebElement GiftCard = driver.findElement(By.xpath("(//input[@type='button'])[3]"));
		
		
		
		GiftCard.click();
		
		Select sel = new Select(GiftCard);
		List<WebElement> click = sel.getOptions();
		
		
		int i= 0;
		for (WebElement webElement : click) {
			GiftCard = driver.findElement(By.xpath("(//input[@type='button'])[3]"));
			sel = new Select (GiftCard);
			//driver.findElement(By.xpath("(//input[@type='button'])[3]")).click();
			//Thread.sleep(2000);
			
			
			
			
			driver.findElement(By.className("recipient-name")).sendKeys("njkn");
			Thread.sleep(2000);
			driver.findElement(By.className("recipient-email")).sendKeys("Abc@gmail.com");
			driver.findElement(By.className("sender-name")).sendKeys("xyz");
			driver.findElement(By.className("sender-email")).sendKeys("Xyz@gmail.com");
			driver.findElement(By.className("message")).sendKeys("Hi i am xyz is was send....");
			driver.findElement(By.xpath("//input[@value= 'Add to cart']")).click();
			sel.deselectByIndex(i++);
			
			
		}
		
		
		
//		driver.findElement(By.xpath("(//input[@type='button'])[3]")).click();
//		Thread.sleep(2000);
//		
//		
//		
//		
//		driver.findElement(By.className("recipient-name")).sendKeys("njkn");
//		Thread.sleep(2000);
//		driver.findElement(By.className("recipient-email")).sendKeys("Abc@gmail.com");
//		driver.findElement(By.className("sender-name")).sendKeys("xyz");
//		driver.findElement(By.className("sender-email")).sendKeys("Xyz@gmail.com");
//		driver.findElement(By.className("message")).sendKeys("Hi i am xyz is was send....");
//		driver.findElement(By.xpath("//input[@value= 'Add to cart']")).click();
		
		
	}
}
