package PopUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemoSite {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
		driver.findElement(By.cssSelector(".btn.btn-danger")).click();
		
		Alert alt = driver.switchTo().alert();
		Thread.sleep(2000);
		alt.accept();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("(//a[@data-toggle=\"tab\"])[2]")).click();
		driver.findElement(By.xpath("//button[@onclick=\"confirmbox()\"]")).click();
		Thread.sleep(2000);
		alt.accept();
		
		driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox ')]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box' )]")).click();
		
		alt.sendKeys("kana");
		String actual = alt.getText();
		System.out.println(actual);
		alt.accept();
		
		WebElement except_data = driver.findElement(By.id("demo1"));
		except_data.getText();
		System.out.println(except_data);
		
//		if (actual.equals(except_data)) {
//			System.out.println("hi");
//		} else {
//			System.out.println("no");
//		}
	}
}
