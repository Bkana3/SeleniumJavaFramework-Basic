package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyWebElement {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		 WebElement dws_logo = driver.findElement(By.xpath("//div[@class='header-logo']"));
		 
		 //System.out.println(dws_logo.isDisplayed());
		 
		 if (dws_logo.isDisplayed()) {
			System.out.println("I am in the dws page");
		} else {
			System.out.println("I an not in DWS page");
		}
		 
		 WebElement register = driver.findElement(By.className("ico-register"));
		 if (register.isEnabled()) {
			register.click();
		} else {
			System.out.println("register element is disable");
		}
		 
		 
	    WebElement male_RadioButton = driver.findElement(By.id("gender-male"));
		 
	    male_RadioButton.click();
	    
	    if (male_RadioButton.isSelected()) {
			System.out.println("radio button is selected");
		} else {
			System.out.println("radio button is not selected");
		}
		 
		 
		 driver.close();
		
	}
}









