package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AbsoluteXpathSearch {

	public static void main(String[] args) throws InterruptedException {
		
		String except_url = "https://demowebshop.tricentis.com/";
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
	 	
	    String current_url = driver.getCurrentUrl();
	    
	    if (current_url.equals(except_url)) {
			System.out.println("I am in DWS page");
	    	
			driver.findElement(By.xpath("html/body/div[4]/div/div/div[3]/form/input")).sendKeys("laptop");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("html/body/div[4]/div/div/div[3]/form/input[2]")).click();
			Thread.sleep(2000);
			
			
			
			
		} else {
			System.out.println("I am not in the DWS page");
		}
	    
	    driver.close();
	 
	}
	
	
}
