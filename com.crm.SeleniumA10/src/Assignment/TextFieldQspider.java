package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFieldQspider {
	
	public static void main(String[] args) throws InterruptedException {
		String ecxept_url = "https://demoapps.qspiders.com/";
		String ecxept_text = "Multiline Text Area";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		String actual_url = driver.getCurrentUrl();
		
		
		if (actual_url.equals(ecxept_url)) {
			System.out.println("hi");
			
			driver.findElement(By.xpath("//img[@alt='image not found']")).click();
			Thread.sleep(2000);
			
			//List<WebElement> actions = driver.findElements(By.xpath("//aside[@class='poppins w-[100%] relative']/div/ul/li"));
			
		}
			
		List<WebElement> actions = driver.findElements(By.xpath("//aside[@class='poppins w-[100%] relative']/div/ul/li"));	
			for (WebElement web : actions) {
				web.click();
			String actual_text = web.getText();
			System.out.println(actual_text);
				if (!actual_text.equals(ecxept_text)) {
					
					if (!web.isDisplayed()) {
						web.findElement(By.xpath("//input[@type='text']")).sendKeys("shivam");
						Thread.sleep(2000);
						
						web.findElement(By.xpath("//input[@type='email']")).sendKeys("shivam@gmail.com");
						//web.findElement(By.id("email")).sendKeys("abc@gmail.com");
						Thread.sleep(2000);
						
						driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
						Thread.sleep(2000);
					} else {
						web.findElement(By.xpath("//input[@type='text']")).sendKeys("shivam");
						Thread.sleep(2000);
						
						web.findElement(By.xpath("//input[@type='email']")).sendKeys("shivam@gmail.com");
						//web.findElement(By.id("email")).sendKeys("abc@gmail.com");
						Thread.sleep(2000);
						
						driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
						Thread.sleep(2000);
					}
//					web.findElement(By.xpath("//input[@type='text']")).sendKeys("shivam");
//					Thread.sleep(2000);
//					
//					web.findElement(By.xpath("//input[@type='email']")).sendKeys("shivam@gmail.com");
//					//web.findElement(By.id("email")).sendKeys("abc@gmail.com");
//					Thread.sleep(2000);
//					
//					driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
//					Thread.sleep(2000);
				}
				
				else {
					
					System.out.println("by");
					web.findElement(By.xpath("//textarea[@type='text']")).sendKeys("shivam");
					Thread.sleep(2000);
					web.findElement(By.xpath("//textarea[@type='email']")).sendKeys("shivam@gmain.com");
					Thread.sleep(2000);
					web.findElement(By.xpath("//textarea[@type='password']")).sendKeys("123456");
					Thread.sleep(2000);
				}
				
			}
			
			Thread.sleep(2000);
			
			driver.close();
		
	}
	
}






























