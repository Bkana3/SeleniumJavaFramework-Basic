package Actions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CapitalAndCountry {
	

	public static void main(String[] args) {
		String except_url = "http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		String actual_url = driver.getCurrentUrl();
		
		if (except_url.equals(actual_url)) {
			System.out.println("I am in the goodies page");
			
			//Actions act = new Actions(driver);
			
			List<WebElement> capital = driver.findElements(By.xpath("//div[@id='dropContent']/div"));
			
			System.out.println(capital.get(2));
			
			List<WebElement> country = driver.findElements(By.xpath("//div[@id='countries']/div"));
			
			
			//act.dragAndDrop(capital, country);
			
			//WebElement hi = driver.findElement(By.xpath("//div[@id='dropContent']"));
			
			
//			for (int i = capital; i < 7; i++) {
//				//capital2 = capital;
//			
//				//List<WebElement> capital = driver.findElements(By.xpath("//div[@id='dropContent']/div"));
//			
//			}
			
			//act.clickAndHold(capital)
			
		} else {
			System.out.println("I am not in the goodies page");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
