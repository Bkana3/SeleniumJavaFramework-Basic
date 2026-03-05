package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaleEleRefException {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		Thread.sleep(1000);
		WebElement Single_select = driver.findElement(By.id("products-orderby"));
		Thread.sleep(1000);
		Select sel = new Select(Single_select);
		
		List<WebElement> Options = sel.getOptions();
		
		int i= 0;
		
		for (WebElement webElement : Options) {
			Single_select = driver.findElement(By.id("products-orderby"));
			sel= new Select (Single_select);
			sel.selectByIndex(i++);
			Thread.sleep(2000);
		}
		 
		 
		 
		 
	}
}
