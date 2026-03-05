package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyByIsMultiple {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/Krishna/Downloads/demo%20(1).html");
		
		WebElement drow_down = driver.findElement(By.id("multiple_cars"));
		
		Select sel = new Select(drow_down);
		
		sel.selectByVisibleText("Ford");
		Thread.sleep(2000);
		
		if (sel.isMultiple()) {
			sel.deselectByVisibleText("Ford");
			Thread.sleep(2000);
		} else {
			System.out.println("It is the single menu drowdown");
		}
	}
}
