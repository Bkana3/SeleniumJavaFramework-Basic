package Assignment;				//go to Event Listeners clear(deleted) the blur all files. 

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBusCalender {
	public static void main(String[] args) throws InterruptedException {
		String except_text = "Bus Tickets";
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		
		WebElement text = driver.findElement(By.className("name_rb_vertical"));
		System.out.println(text.getText());
		
		String actual_text = text.getText();
		
		if (actual_text.equals(except_text)) {
			System.out.println("Welcome to RedBus application");
			
			driver.findElement(By.id("src")).sendKeys("pune");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//text[text()='Pune']")).click();
			Thread.sleep(2000);
			driver.findElement(By.id("dest")).sendKeys("nanded");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//text[text()='Nanded']")).click();
			Thread.sleep(2000);
			
			//driver.findElement(By.id("Layer_1")).click();
			
			while (true) {
				try {
					driver.findElement(By.xpath("(//div[@class='DayTilesWrapper__RowWrap-sc-19pz9i8-1 fGGTDM'])[5]/span/div[5]/span")).click();
					Thread.sleep(2000);
					break;
				} catch (Exception e) {
					driver.findElement(By.id("Layer_1")).click();
					Thread.sleep(2000);
				}
			}
			
			
			
			
			
			
			
			
//			for(;;){
//				try {
//					//driver.findElement(By.xpath("//DIV[contains(@class,'sc-jzJRlG hrJoeL')]/DIV/DIV/DIV[3]/DIV[5]/SPAN/DIV[5]/SPAN")).click();
//					driver.findElement(By.xpath("//span[text()='23 May']")).click();
//					break;
//				}
//				catch (Exception e) {
//					//driver.findElement(By.tagName("svg"));
//					//driver.findElement(By.xpath("//*[local-name()='svg' and normalize-space(.)='Icons_SVG__redone']"));
//					driver.findElement(By.xpath("//*[local-name()='svg' and normalize-space(.)='Icons_SVG__redone']")).click();
//					
//				} 
//				
////				finally {
////					driver.findElement(By.xpath("//*[local-name()='svg' and normalize-space(.)='Icons_SVG__redone']")).click();
////				}
//			}
			//driver.findElement(By.xpath("//span[text()='23 May']")).click();
			
			
//			while (true) {
//				  try {
//	                    driver.findElement(By.xpath("//span[text()='23 May']")).click();
//	                    break;
//	                } catch (Exception e) {
//	                    driver.findElement(By.xpath("//button[contains(@class, 'next')]")).click();
//	                }
//			}
			
			
		} else {
			System.out.println("please enter correct url");
		}
		
	}
}
