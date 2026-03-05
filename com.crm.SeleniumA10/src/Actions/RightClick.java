package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		WebElement rigthClick = driver.findElement(By.cssSelector(".context-menu-one.btn.btn-neutral"));
		//act.contextClick(rigthClick).perform();
		Thread.sleep(2000);
		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
		//act.click(copy).perform();
		//act.contextClick(rigthClick).click(copy).perform();
		Thread.sleep(2000);
		//rigthClick.click();                                // exception
		
		try {
			rigthClick.click();
			System.out.println("PopUp is not displayed");
		} catch (Exception e) {
			System.out.println("PopUp is displayed");
		}
		
		
	driver.close();	
		
	}
}




















