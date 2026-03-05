package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingByAxis {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://omayo.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000);");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,500);");
		Thread.sleep(2000);
//		
//		js.executeAsyncScript("window.scrollBy(0,-500)");
		
//		WebElement dropdown = driver.findElement(By.className("dropbtn"));
//		js.executeAsyncScript("arguments[0].scrollIntoView(false);",dropdown );//tageted element in downside
//		
//		js.executeAsyncScript("arguments[0].scrollIntoView(true);",dropdown );//trageted element in topside
		
		
	}
}
