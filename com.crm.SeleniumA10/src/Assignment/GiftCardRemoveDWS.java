package Assignment;

import java.util.ArrayList;
import java.util.List;
import java.lang.String;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GiftCardRemoveDWS {
	public static void main(String[] args) throws InterruptedException {
		String except_url = "https://demowebshop.tricentis.com/";
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String actual_url = driver.getCurrentUrl();
		
		
		if (except_url.equals(actual_url)) {
			
			driver.findElement(By.className("ico-login")).click();
			driver.findElement(By.id("Email")).sendKeys("shivam_@gmail.com");
			driver.findElement(By.id("Password")).sendKeys("987456123");
			driver.findElement(By.id("RememberMe")).click();
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//ul[@class=\"top-menu\"]//li[7]//a")).click();
			Thread.sleep(2000);
			

			WebElement card1 = driver.findElement(By.xpath("//a[text()='$5 Virtual Gift Card']/../following-sibling::div[3]/div/span"));
			System.out.println(card1.getText());
			int value1 = Integer.parseInt(card1.getText().replaceAll("[^0-9]", ""));
			//String value1 = card1.getText();
			
			WebElement card2 = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']/../following-sibling::div[3]/div/span"));
			System.out.println(card2.getText());
			int value2 = Integer.parseInt(card2.getText().replaceAll("[^0-9]", ""));
			//String value2 = card2.getText();
			
			WebElement card3 = driver.findElement(By.xpath("//a[text()='$50 Physical Gift Card']/../following-sibling::div[3]/div/span"));
			System.out.println(card3.getText());
			int value3 = Integer.parseInt(card3.getText().replaceAll("[^0-9]", ""));
			//String value3 = card3.getText();
			
			WebElement card4 = driver.findElement(By.xpath("//a[text()='$100 Physical Gift Card']/../following-sibling::div[3]/div/span"));
			System.out.println(card4.getText());
			int value4 = Integer.parseInt(card4.getText().replaceAll("[^0-9]", ""));
			//String value4 = card4.getText();
			
			List<WebElement> add_cart = driver.findElements(By.xpath("//input[@value=\"Add to cart\"]"));
			
			for (WebElement web : add_cart) {
				web.click();
				System.out.println(web.getText());
				Thread.sleep(2000);
				driver.findElement(By.className("recipient-name")).sendKeys("abc");
				Thread.sleep(2000);
				
				try {
					driver.findElement(By.className("recipient-email")).sendKeys("abc@gmail.com");
					Thread.sleep(2000);
					driver.findElement(By.className("message")).sendKeys("Hi hello");
					Thread.sleep(2000);
				} catch (Exception e) {
					driver.findElement(By.className("message")).sendKeys("Hi hello");
					Thread.sleep(2000);
				}
				
				//driver.findElement(By.)
				driver.findElement(By.xpath("//input[@value=\"Add to cart\"]")).click();
				
				driver.navigate().back();
				
			}
			
			
			driver.findElement(By.className("cart-label")).click();
			Thread.sleep(2000);

			if (value1 > value2 && value1> value3 && value1> value4 ) {
				
				System.out.println("1");
				driver.findElement(By.xpath("//tr[@class=\"cart-item-row\"][1]/td/input")).click();
				
			} else if (value2 > value1 && value2> value3 && value2>value4) {
				System.out.println("2");
				driver.findElement(By.xpath("//tr[@class=\"cart-item-row\"][2]/td/input")).click();
				
			} else if (value3 > value1 && value3> value2 && value3> value4) {
				System.out.println("3");
				driver.findElement(By.xpath("//tr[@class=\"cart-item-row\"][3]/td/input")).click();
				
			} else if (value4 >value1 && value4>value2 && value4> value3) {
				System.out.println("4");
				Thread.sleep(3000);
				driver.findElement(By.xpath("//tr[@class=\"cart-item-row\"][4]/td/input")).click();
			}
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@name=\"updatecart\"]")).click();
			
			
			Thread.sleep(4000);
			
			//driver.findElement(By.xpath("//a[@class=\"account\"]")).click();
			
		} 
		else {
			System.out.println("We are not in DWS page");
		}
		
		
		driver.close();
	}
}











































