package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru99 {
	public static void main(String[] args) {
		String except_url = "https://demo.guru99.com/test/simple_context_menu.html";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
	   String actual_url = driver.getCurrentUrl();
	   
	   if (actual_url.equals(except_url)) {
		System.out.println("You are in the guru 99 page");
		
		Actions act= new Actions(driver);
		WebElement doubleClick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		//act.doubleClick(doubleClick).perform();
		
			try {
				doubleClick.click();
				System.out.println("The pop is not displayed ");
				
			} catch (Exception e) {
				System.out.println("The pop is displayed");
			}
	   }
	   else {
		System.out.println("You are not in guru 99 page");
	   }
	     
	   driver.close(); 	
	}	
}








