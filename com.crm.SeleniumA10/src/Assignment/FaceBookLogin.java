package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FaceBookLogin {
	
	public static void main(String[] args) throws InterruptedException {
		String excepted_url = "https://www.facebook.com/";
		
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.get("https://www.facebook.com/");
		String current_url = driver.getCurrentUrl();
		Thread.sleep(2000);
		if (excepted_url.equals(current_url)) {
			System.out.println("Your are in the FaceBook page");
			
			WebElement Button = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
			
			if (Button.isEnabled()) {
				Button.click();
				Thread.sleep(2000);
				
				driver.findElement(By.name("firstname")).sendKeys("krishna");
				Thread.sleep(2000);
				driver.findElement(By.name("lastname")).sendKeys("Bejgaamwar");
				Thread.sleep(2000);
				
				WebElement day = driver.findElement(By.id("day"));
				
				Select sel = new Select (day);
				sel.selectByVisibleText("1");
				Thread.sleep(2000);
				
			    WebElement month = driver.findElement(By.name("birthday_month"));
			    Select sel2 = new Select (month);
			    sel2.selectByIndex(2);
			    Thread.sleep(2000);
			    
			    WebElement year = driver.findElement(By.name("birthday_year"));
				Select sel3 = new Select (year);
				sel3.selectByValue("2000");
				Thread.sleep(2000);
				
				driver.findElement(By.xpath("//input[@value='2']")).click();
				Thread.sleep(2000);
				
				driver.findElement(By.xpath("(//input[@data-type='text'])[5]")).sendKeys("9289647826");
				Thread.sleep(2000);
				
				driver.findElement(By.xpath("//input[@data-type='password']")).sendKeys("Abc5289");
				Thread.sleep(2000);
				
			} else {
				System.out.println("The Button is not enabled");
			}
			
		} else {
			System.out.println("Your are not in the FaceBook page");
			 
		}
		
		//driver.navigate().refresh();
		//Thread.sleep(2000);
		
		driver.close();
		
		
	}
}





















