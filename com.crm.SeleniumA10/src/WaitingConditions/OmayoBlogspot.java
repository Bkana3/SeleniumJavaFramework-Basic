//Both the implicitlyWait & ExpectedWait
package WaitingConditions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoBlogspot {
	
	public static void main(String[] args) {
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.get("https://omayo.blogspot.com/");
		
		driver.findElement(By.className("dropbtn")).click();
		driver.findElement(By.linkText("Facebook")).click();
		driver.navigate().back();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Button3']")));
		driver.findElement(By.xpath("//input[@value='Button3']")).click();
		//System.out.println(button.getText());
	
		Alert alt= driver.switchTo().alert();
		alt.accept();	
		
		driver.close();
	}
}
