package Basic;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	
	public static void main (String []args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver ();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.bing.com");
		String phandle = driver.getWindowHandle(); 
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='cdxCopilotIconBg']")).click();
		Thread.sleep(2000);
		Set<String> child = driver.getWindowHandles();
		
		child.remove(phandle);
		for (String str : child) {
			driver.switchTo().window(str);
		}
		driver.findElement(By.id("userInput")).sendKeys("where is the match of india");
		
		driver.switchTo().window(phandle);
		driver.findElement(By.id("images")).click();
		//driver.close();
		
	}
}
