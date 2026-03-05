package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementEx {
	public static void main(String[] args) throws InterruptedException {
		
		String except_url = "https://demowebshop.tricentis.com/";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		String actual_url = driver.getCurrentUrl();
		
		if (actual_url.equals(except_url)) {
			System.out.println("I am in the DSW page");
			
			WebElement Search_text = driver.findElement(By.tagName("input"));
			
			Thread.sleep(3000);
			
			Search_text.sendKeys("laptop");
			
			Thread.sleep(2000);
			
			
		} else {
			System.out.println("I am not in the DSW page");
		}
		
		driver.close();
		}
}
