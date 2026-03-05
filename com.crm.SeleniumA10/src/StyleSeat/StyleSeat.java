package StyleSeat;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class StyleSeat {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver  =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.styleseat.com/m/");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//*[name()='svg']//*[local-name()='path' and @clip-rule='evenodd'])[1]")).click();
		driver.findElement(By.xpath("//div[text()='Manage your business']")).click();
		driver.findElement(By.xpath("//a[text()='Get Started Today']")).click();
	}
}
                      