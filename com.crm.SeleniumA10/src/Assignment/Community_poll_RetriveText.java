package Assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Community_poll_RetriveText {
	
	static WebDriver driver = null;
	public static void perCondition(String browser) {
		if (browser.equalsIgnoreCase("browser")) {
			driver= new ChromeDriver();
			
		}else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		} 
		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("InternetExplorer")) {
			driver = new InternetExplorerDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void login() {
		driver.findElement(By.cssSelector(".ico-login")).click();
		driver.findElement(By.cssSelector(".email")).sendKeys("shivam_@gmail.com");
		driver.findElement(By.cssSelector(".password")).sendKeys("987456123");
		driver.findElement(By.cssSelector("#RememberMe")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
	}
	
	public static void communityPoll() throws InterruptedException {
		List<WebElement> community = driver.findElements(By.xpath("//ul[@class='poll-options']/li/label"));
		
		for (WebElement web : community) {
			web.click();
			System.out.println(web.getText());
			
			 //List<WebElement> text = web.findElements(By.xpath("//li[@class='answer']"));
			
//			for (WebElement webElement : text) {
//				webElement.getText();
//			}			
			//WebElement text = web.findElement(By.xpath("//input[@name='pollanswers-1']/../following-sibling::li/label"));
			//text.getText();
			Thread.sleep(4000);
			}
	}
	
	public static void logout() {
		driver.findElement(By.className("ico-logout")).click();
	}
	
	public static void postCondition() {
		driver.quit();
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		perCondition("chrome");
		login();
		communityPoll();
		logout();
		postCondition();
	}
}














































