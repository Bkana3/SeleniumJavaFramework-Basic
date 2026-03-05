package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Calendar {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("disable-notifications");
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("15/03/2025")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@id='rdatelbl']")).click();
		Thread.sleep(3000);
//		driver.findElement(By.id("img2Nex")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.id("img2Nex")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.id("snd_5_13/06/2025")).click();
//		Thread.sleep(2000);
		
		
		while (true) {													//for(;;)
			try {
				driver.findElement(By.id("snd_5_13/06/2025")).click();
				break;
			} catch (Exception e) {
				driver.findElement(By.id("img2Nex")).click();
			}
		}
		
		//Thread.sleep(2000);
		//driver.close();
	}
}
