package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskOnChildBrowser {

	public static void main(String[] args) throws InterruptedException {
		String giallo_url = "https://www.giallozafferano.com/";
		String oliveGarden_url = "https://www.olivegarden.com/home";
		String barbeque_url = "https://www.barbequenation.com/";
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
		for (String str : allWindow) {
			if (!str.equals(parentWindow)) {
				driver.switchTo().window(str);
				driver.manage().window().maximize();
				Thread.sleep(2000);
				String actual_url = driver.getCurrentUrl();
				if (giallo_url.equals(actual_url)) {
					driver.findElement(By.xpath("(//button[@role='button'])[2]")).click();
					driver.findElement(By.id("gz-header-search-input")).sendKeys("pasta");
					Thread.sleep(1000);
					driver.findElement(By.xpath("(//span[@class='gz-icon gz-btn-icon'])[2]")).click();
					Thread.sleep(2000);
					driver.close();
				}
				
				if (oliveGarden_url.equals(actual_url)) {
					driver.findElement(By.id("onetrust-accept-btn-handler")).click();
					driver.findElement(By.xpath("//a[text()=' Order Now ']")).click();
					driver.close();
				}
				
				if (barbeque_url.equals(actual_url)) {
					driver.findElement(By.linkText("Happiness card")).click();
					driver.close();
				}
				
			}
		}

	}

}