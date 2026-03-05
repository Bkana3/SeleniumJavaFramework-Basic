package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MultipleChild {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("file:///C:/Users/Krishna/Downloads/MultipleWindow%20(1).html");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type='button']")).click();
		Thread.sleep(2000);
		// get all the window handles 
		Set<String> allWindow = driver.getWindowHandles();
		String parentWindow = driver.getWindowHandle();
	    // 4) close only the parent page 
		for (String str : allWindow) {
			if (!str.equals(parentWindow)) {
				driver.switchTo().window(str);
				driver.manage().window().maximize();
				Thread.sleep(2000);
			}
		}
		driver.switchTo().window(parentWindow);
		driver.close();
	}
}
