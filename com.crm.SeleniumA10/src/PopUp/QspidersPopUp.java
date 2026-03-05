package PopUp;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QspidersPopUp {

	public static void main(String[] args) throws InterruptedException {
		String login_url = "https://demoapps.qspiders.com/ui/browser/Login";
		String signup_url = "https://demoapps.qspiders.com/ui/browser/SignUp";
		String signupPage_url = "https://demoapps.qspiders.com/ui/browser/SignUpPage";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("(//img[@alt='image not found'])[1]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Multiple Tabs']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Click to open multiple tabs']")).click();
		Thread.sleep(2000);
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		for (String str : child) {
			driver.switchTo().window(str);
			String actual_url = driver.getCurrentUrl();
			if (login_url.equals(actual_url)) {
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("krishna");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("krishna1212");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[text()='Login']")).click();
			Thread.sleep(1000);
			driver.close();
			}
		if (signup_url.equals(actual_url)) {
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='username']")).sendKeys("krishna");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='email']")).sendKeys("krishna@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("krishna1212");
			Thread.sleep(1000);
			driver.close();
			
		}
		if (signupPage_url.equals(actual_url)) {
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='email']")).sendKeys("krishna@gmail.com");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='password']")).sendKeys("krishna1212");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys("krishna1212");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			driver.close();
		}
	  }
	}
}







