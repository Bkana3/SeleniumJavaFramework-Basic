package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Qspideriframe {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//section[text()='Web Elements']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("(//a['Default'])[2]")).click();
		Thread.sleep(2000);
		
		WebElement Default = driver.findElement(By.xpath("//div[@class=\'px-8 pt-8 rounded-xl\']/iframe"));
		
		driver.switchTo().frame(Default);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("shiva");
		driver.findElement(By.id("password")).sendKeys("shiva@123");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		
		//====================================================================================================================================
		
		driver.switchTo().parentFrame();
		
		driver.findElement(By.xpath("(//a['Nested iframe'])[3]")).click();
		Thread.sleep(2000);
		
		WebElement embbed = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/iframe"));
		
		driver.switchTo().frame(embbed);
		
		WebElement nested = driver.findElement(By.xpath("//div[@class='form_container']/iframe"));
		
		driver.switchTo().frame(nested);
		
		driver.findElement(By.id("email")).sendKeys("shiva@gmail.com");
		driver.findElement(By.id("password")).sendKeys("shiva@123");
		driver.findElement(By.id("confirm-password")).sendKeys("shiva@123");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		
	//========================================================================================================================================
		
		
		driver.findElement(By.xpath("(//a['Multiple iframe'])[4]")).click();
		Thread.sleep(2000);
		WebElement multiple = driver.findElement(By.xpath("//div[@class='w-1/2']/iframe"));
		driver.switchTo().frame(multiple);
		
		driver.findElement(By.id("email")).sendKeys("shiva@gmail.com");
		//Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("shiva@123");
		driver.findElement(By.id("confirm-password")).sendKeys("shiva@123");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		//Thread.sleep(2000);
		WebElement multiple2 = driver.findElement(By.xpath("(//div[@class='w-1/2'])[2]/iframe"));
		driver.switchTo().frame(multiple2);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("shiva");
		driver.findElement(By.id("password")).sendKeys("shiva@123");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		
		driver.switchTo().defaultContent();
		//Thread.sleep(2000);
		
		
	//==============================================================================================================================================
		
		driver.findElement(By.xpath("(//a['Nested with Multiple iframe'])[5]")).click();
		Thread.sleep(2000);
		
		WebElement embedded = driver.findElement(By.xpath("//div[@class='px-8 pt-8 rounded-xl ']/iframe"));
		driver.switchTo().frame(embedded);
		//Thread.sleep(2000);
		
		WebElement sub_embedded = driver.findElement(By.xpath("//div[@class='form_container']/iframe"));
		driver.switchTo().frame(sub_embedded);
		//Thread.sleep(2000);
		
		WebElement sub2_embedded = driver.findElement(By.xpath("//div[@class='form-group']/iframe"));
		driver.switchTo().frame(sub2_embedded);
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys("shiva@gmail.com");
		//Thread.sleep(2000);
		
		driver.switchTo().parentFrame();
		
		WebElement nested1 = driver.findElement(By.xpath("(//div[@class='form-group'])[2]/iframe"));
		driver.switchTo().frame(nested1);
		driver.findElement(By.id("password")).sendKeys("shiva@123");
		
		
		driver.switchTo().parentFrame();
		
		WebElement nested2 = driver.findElement(By.xpath("(//div[@class='form-group'])[3]/iframe"));
		driver.switchTo().frame(nested2);
		driver.findElement(By.id("confirm")).sendKeys("shiva@123");
		Thread.sleep(2000);
		
		driver.switchTo().parentFrame();
		
		WebElement nested3 = driver.findElement(By.xpath("(//div[@class='form-group'])[4]/iframe"));
		driver.switchTo().frame(nested3);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(2000);
		
		driver.close();
	
	}
}
