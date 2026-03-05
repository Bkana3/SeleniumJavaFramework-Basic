package Practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import dev.failsafe.internal.util.Durations;

public class example {
	
	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Actions act= new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		
		String parent = driver.getWindowHandle();
		
		driver.findElement(By.linkText("Facebook")).click();
		
	    Set<String> list = driver.getWindowHandles();
	    list.remove(parent);
	    
	    for (String str : list) {
			driver.switchTo().window(str);
		}
	    
	    driver.findElement(By.name("email")).sendKeys("kjhh");
	    
	}
}
