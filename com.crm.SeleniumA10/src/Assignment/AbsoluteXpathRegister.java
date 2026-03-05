package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class AbsoluteXpathRegister {

	public static void main(String[] args) throws InterruptedException {
		String except_title = "Demo Web Shop";
		
		EdgeDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		String current_title = driver.getTitle();
		
		//System.out.println(current);
		
		
		if (current_title.equals(except_title)) {
			System.out.println("I am in DWS page");
			
			driver.findElement(By.xpath("html/body/div[4]/div/div/div[2]/div/ul/li/a")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div/div/input")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[2]/input")).sendKeys("Shivam");
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[3]/input")).sendKeys("Kokne");
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[2]/div[2]/div[4]/input")).sendKeys("shivam_@gmail.com");
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div/input")).sendKeys("987456123");
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[2]/input")).sendKeys("987456123");
			Thread.sleep(2000);
			driver.findElement(By.xpath("html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[4]/input")).click();
			Thread.sleep(2000);
			
		} else {
			System.out.println("I am not in DWS page");
		}
		
		driver.close();
	}
}





