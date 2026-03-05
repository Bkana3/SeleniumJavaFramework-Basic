package UtilityClass;

import org.openqa.selenium.By;

public class ByUsingUtility extends BaseClass{


	public static void main(String[] args) throws InterruptedException {
		perCondition();
		Thread.sleep(2000);
		login();
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		logout();
		Thread.sleep(2000);
		postCondition();
	}
		
	
}


//