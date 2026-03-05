package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeInde_Dep {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[contains(text(), 'Digital downloads')]")).click();
		Thread.sleep(2000);
		
		WebElement Album = driver.findElement(By.xpath("//a[text()= '3rd Album']/../following-sibling::div[3]/div/span"));
		System.out.println(Album.getText());
		Thread.sleep(2000);
		
		WebElement Music1 = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
		System.out.println(Music1.getText());
		Thread.sleep(2000);
		
		WebElement Music2 = driver.findElement(By.xpath("(//a[text()='Music 2']/../following-sibling::div[3]/div/span)[2]"));
		System.out.println(Music2.getText());
		Thread.sleep(2000);
		
		
		//driver.findElement(By.xpath("(//a[text()='Music 2']/../following-sibling::div[3]/div/span)[2]")).getText();
		
		driver.close();
	}
}
