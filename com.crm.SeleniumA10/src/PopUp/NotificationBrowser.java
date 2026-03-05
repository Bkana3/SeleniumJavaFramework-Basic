	package PopUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NotificationBrowser {

		public static void main(String[] args) throws InterruptedException, AWTException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.easemytrip.com/");
			Thread.sleep(6000);
			Robot r = new Robot();
			r.keyPress(KeyEvent.VK_TAB);
			Thread.sleep(5000);
			r.keyPress(KeyEvent.VK_TAB);
			Thread.sleep(5000);
			r.keyPress(KeyEvent.VK_TAB);
			Thread.sleep(5000);
			r.keyPress(KeyEvent.VK_ENTER);
			Thread.sleep(5000);
			r.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(8000);
			//r.keyRelease(KeyEvent.VK_ENTER);
			driver.close();
		}

}
