//SCR6884 - TC_Verify if user is able to Scroll text which is present in Manage Your Business
package StyleSeat;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Styleseat2 {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.styleseat.com/m/");
		
		//Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[name()='svg']//*[local-name()='path' and @clip-rule='evenodd'])[1]")).click();
		driver.findElement(By.xpath("//div[text()='Manage your business']")).click();
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
//		js.executeScript("windows.scrollBy(0,1000)");
		
		 WebElement drowpdown = driver.findElement(By.xpath("//a[text()='Learn More About Payments']"));
		 js.executeAsyncScript("arguments[0].scrollIntoView(false);",drowpdown);
		
		
	}
}
