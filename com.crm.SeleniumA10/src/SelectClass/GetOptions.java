package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOptions {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("file:///C:/Users/Krishna/Downloads/demo%20(1).html");
		Thread.sleep(1000);
		WebElement single_dropdown = driver.findElement(By.id("standard_cars"));
		//WebElement Multi_dropdown = driver.findElement(By.id("multiple_cars"));
		Thread.sleep(1000);
		Select sel = new Select(single_dropdown);
		
		 List<WebElement> options = sel.getOptions();
		 Thread.sleep(1000);
		 int i =0;
		 for (WebElement webElement : options) {
			sel.selectByIndex(i++);
			Thread.sleep(1000);
		}
	}
}
