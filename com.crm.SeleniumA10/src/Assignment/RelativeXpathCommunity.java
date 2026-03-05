package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathCommunity {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		WebElement community = driver.findElement(By.xpath("//strong[text()='Community poll']")); //Xpath By Textfunction 
		
		//community.click();
		
		
		
		//driver.navigate().back();
		
		System.out.println(community.getText());
		
	}
}
