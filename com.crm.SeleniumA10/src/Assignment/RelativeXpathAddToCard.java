package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathAddToCard {

	public static void main(String[] args) throws InterruptedException {
		String excepted_url = "https://demowebshop.tricentis.com/";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		String current_url = driver.getCurrentUrl();
		
		
		if (current_url.equals(excepted_url)) {
			System.out.println("I am in the DWS page");
			Thread.sleep(2000);
			
			driver.findElement(By.linkText("Log in")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@class='email']")).sendKeys("Bzc@gmail.com");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@class='password']")).sendKeys("123456789");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='RememberMe']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//html/body/div[4]/div/div[4]/div[3]/div/div/div[3]/div[2]/div/div/a/img")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='giftcard_2.RecipientName']")).sendKeys("swapnil");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='giftcard_2.RecipientEmail']")).sendKeys("Swapnil@gmail.com");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@data-val='true']")).clear();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//input[@data-val='true']")).sendKeys("2");
			Thread.sleep(2000);
			
			driver.findElement(By.cssSelector("#add-to-cart-button-2")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.linkText("Shopping cart")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.className("ico-logout")).click();
			Thread.sleep(7000);
			
		} else {
			System.out.println("I am not in the DWS page");
		}
		
		driver.close();
		//Thread.sleep(2000);
	}
}
