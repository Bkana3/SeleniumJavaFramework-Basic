package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AgodaCalender {
	public static void main(String[] args) throws InterruptedException {
		String except_url = "https://www.agoda.com/";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.agoda.com/");
		String actual_url = driver.getCurrentUrl();
		Thread.sleep(2000);
		
		if (actual_url.contains(except_url)) {
			System.out.println("Welcome to Agoda application");
			
			driver.findElement(By.className("SearchBoxTextDescription__title")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[@data-selenium-date=\"2025-03-16\"]")).click();
			Thread.sleep(2000);
			
//			driver.findElement(By.xpath("(//div[@class=\"SearchBoxTextDescription__title\"])[2]")).click();
//			Thread.sleep(5000);
			
//			WebElement button = driver.findElement(By.xpath("//div[@id=\"FocusTrap\"]/div/div/div/div[2]/button"));
//			button.click();
				
			while (true) {
				try {
					driver.findElement(By.xpath("//span[@data-selenium-date=\"2025-07-13\"]")).click();
					break;
				} catch (Exception e) {
//					WebElement button = driver.findElement(By.xpath("//div[@id=\"FocusTrap\"]/div/div/div/div[2]/button"));
//					button.click();
					driver.findElement(By.xpath("//div[@id=\"FocusTrap\"]/div/div/div/div[2]/button")).click();
					
				}
			}
			
			driver.close();
		} else {
			System.out.println("please enter correct url");
		}
		
	}
}

