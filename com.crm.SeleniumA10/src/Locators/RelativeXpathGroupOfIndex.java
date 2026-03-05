package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathGroupOfIndex {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("Hello");     //Xpath By Group Of index 
		
		WebElement surrent = driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]"));  //Xpath By contains function
		
		surrent.click();
		
		
		
		
//		Independent And Dependent Xpath :- Step
//												  1] Find the independent Element.
//		                                        2] Traversing to the dependent Element.(change)

		
		//driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));)
		WebElement money = driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));
		
		System.out.println(money.getText());




	}	
}







