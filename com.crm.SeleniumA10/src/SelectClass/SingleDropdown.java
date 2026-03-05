package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleDropdown {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/Krishna/Downloads/demo%20(1).html");
		Thread.sleep(2000);
		
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		
		Select sel = new Select (singleSelect);
		
		sel.selectByVisibleText("Jaguar");
		Thread.sleep(2000);
		
		sel.selectByValue("toy");
		Thread.sleep(2000);
		
		sel.selectByIndex(1);
		Thread.sleep(2000);
		
//		sel.deselectAll();// It will return exception because it is single select. (java.lang.UnsupportedOperationException)
//		Thread.sleep(2000);

		driver.close();
		
		
	}
}
