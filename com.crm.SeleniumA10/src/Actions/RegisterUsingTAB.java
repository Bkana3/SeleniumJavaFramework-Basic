package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RegisterUsingTAB {
	public static void main(String[] args) throws InterruptedException {
		//except_url ="https://demowebshop.tricentis.com/";
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement register = driver.findElement(By.className("ico-register"));
		Thread.sleep(2000);
		
		if (register.isEnabled()) {
			System.out.println("It is enabled");
			
			register.click();
			Thread.sleep(2000);
			Actions act= new Actions(driver);
			WebElement gender = driver.findElement(By.id("gender-male"));
			Thread.sleep(1000);
			//act.keyDown(Keys.TAB).click().perform();
			act.keyDown(Keys.TAB).sendKeys(gender ).perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).sendKeys("krishna").perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).sendKeys("bejgamwar").perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).sendKeys("krishnabejgamwar17@gmail.com").perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).sendKeys("kana@23").perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).sendKeys("kana@23").perform();
			Thread.sleep(1000);
			act.keyDown(Keys.TAB).click().perform();
			Thread.sleep(2000);
			
			driver.close();
		} else {
			System.out.println("It is not enabled");
		}
		
		
		
	}

	private static CharSequence click() {
		// TODO Auto-generated method stub
		return null;
	}
}
