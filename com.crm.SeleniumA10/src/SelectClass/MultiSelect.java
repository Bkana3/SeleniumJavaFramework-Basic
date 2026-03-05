package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelect {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/Krishna/Downloads/demo%20(1).html");
		
		
		//Select any data in multiSelect dropDown menu
		
		WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
		
		Select sel = new Select (multiSelect);
		
		sel.selectByVisibleText("Audi");
		Thread.sleep(2000);
		//sel.selectByVisibleText("Ford");
		sel.selectByValue("for");
		Thread.sleep(2000);
		sel.selectByIndex(2);
	
		Thread.sleep(2000);
	
//		sel.deselectByIndex(2);
//		Thread.sleep(2000);
//		sel.deselectByValue("aud");
//		Thread.sleep(2000);
//
//		sel.deselectByVisibleText("Ford");
		
		sel.deselectAll();
		
	}
}












