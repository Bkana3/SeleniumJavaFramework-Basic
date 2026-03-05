package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RelativeXpath {
	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement register = driver.findElement(By.xpath("//a[@class='ico-register']"));  // Xpath By attribute
		//register.click();
		Thread.sleep(2000);
		
		driver.navigate().back();
		System.out.println(register.getText());
		Thread.sleep(2000);
	}
}
