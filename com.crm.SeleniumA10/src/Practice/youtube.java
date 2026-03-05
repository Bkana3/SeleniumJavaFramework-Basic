package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class youtube {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver() ;
		driver.manage().window().maximize();
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(25));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		driver.get("https://www.youtube.com/");
		
		WebElement search = driver.findElement(By.name("search_query"));
		search.click();
		
		//wait.until(ExpectedConditions.elementToBeClickable(null))
		search.sendKeys("taarak mehta ka ulta chashma");
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='i0']/div")));
		driver.findElement(By.xpath("//div[@id='i0']/div")).click();
		
		
		driver.findElement(By.xpath("(//a[@id='thumbnail'])[2]")).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Skip']")));
		driver.findElement(By.xpath("//div[text()='Skip']")).click();
		//search.click();
	}
}
