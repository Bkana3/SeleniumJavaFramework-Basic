package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyThecurrentData {
	
	public static void main(String[] args) {
		String except_data = "jwellary";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement Search_field = driver.findElement(By.id("small-searchterms"));
		Search_field.sendKeys(except_data);
		
		String actual_data = Search_field.getAttribute("value");
		
		if (actual_data.equals(except_data)) {
			System.out.println("passed data and current data is same");
			driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
			
		} else {
			System.out.println("passed data and current data is not same");
		}
		
		
	}
}
