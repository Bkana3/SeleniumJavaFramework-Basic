package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ChildBrowser {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String parentHandle = driver.getWindowHandle();
		System.out.println(parentHandle);
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()= 'Facebook']")).click();
		Set<String> child = driver.getWindowHandles();
		child.remove(parentHandle);
		System.out.println(child);
		
		for (String str : child) {
			driver.switchTo().window(str);
		}
		
		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		
		
		
	}
}
