package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddCardByfindEles {
 
	public static void main(String[] args) throws InterruptedException {
		String title = "Demo Web Shop. Digital downloads";
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Digital downloads")).click();
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		String current = driver.getTitle();
		
		if (current.equals(title)) {
			System.out.println("I am in the Digital Downloads page");
			
			List<WebElement> AddToCard = driver.findElements(By.xpath("//input[@value='Add to cart']"));
			
			for (WebElement webElement : AddToCard) {
				webElement.click();
				Thread.sleep(2000);
			}
			
			driver.findElement(By.cssSelector(".cart-label")).click();
			Thread.sleep(3000);
			
			
			WebElement Album = driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::td[3]/span[2]"));
			//Album.click();
			System.out.println(Album.getText());
			//driver.findElement(By.xpath(current))
			String value1 = Album.getText();
			
			WebElement Music1 = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::td[3]/span[2]"));
			System.out.println(Music1.getText());
			String value2 = Music1.getText();
			//Thread.sleep(2000);
			
			WebElement Music2 = driver.findElement(By.xpath("(//a[text()='Music 2']/../following-sibling::td[3]/span[2])[2]"));
			System.out.println(Music2.getText());
			String value3 = Music2.getText();
			//Thread.sleep(2000);
			
			
			WebElement max = driver.findElement(By.xpath("(//span[@class='product-unit-price'])[2]"));
			String maxvalue = max.getText();
			//System.out.println(maxvalue);
			
			if (value1.equals(maxvalue)) {
				//System.out.println("value1");
				driver.findElement(By.xpath("//tr[@class='cart-item-row']/td/input")).click();
				Thread.sleep(2000);
				
			} 
			else if(value2.equals(maxvalue)) {
					//System.out.println("value2");
					driver.findElement(By.xpath("(//tr[@class=\"cart-item-row\"]/td/input)[3]")).click();
					Thread.sleep(2000);
					
			}
			else if(value3.equals(maxvalue))
			{
				//System.out.println("value3");
				driver.findElement(By.xpath("(//tr[@class='cart-item-row']/td/input)[5]")).click();
				Thread.sleep(2000);
			}
			else {
				System.out.println("It is wrong input");
			}
			
			driver.findElement(By.cssSelector(".button-2.update-cart-button")).click();
			Thread.sleep(3000);
		
		} else {
			System.out.println("I am not in the Digital Downloads page");
		}

		

		driver.close();
		
	}
}































