package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName_Loc {
	public static void main(String[] args) throws InterruptedException {
		
		String expected_url = "https://demowebshop.tricentis.com/";
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//waiting condition
		Thread.sleep(2000);
		
		//Enter a url
		driver.get("https://demowebshop.tricentis.com/");
		
		String actual_url = driver.getCurrentUrl();
		
		if (actual_url.equals(expected_url)) {
			System.out.println("I am in DMS page");
			
			WebElement search_field = driver.findElement(By.tagName("input"));
			
			System.out.println(search_field);
			
			Thread.sleep(3000);
			
			search_field.sendKeys("Laptop");
			
		} 
		else {
			System.out.println("I am not in DMS page");
		}
	}
}
