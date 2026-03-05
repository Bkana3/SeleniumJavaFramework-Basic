package UtilityClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting {
	
	public static void crossBrowser(String browser){
		if (browser.equals("browser")) {
			ChromeDriver driver = new ChromeDriver();
		}
		else if (browser.equals("edge")) {
			EdgeDriver driver1 = new EdgeDriver();
		}
		else if (browser.equals("firefox")) {
			FirefoxDriver driver2=  new FirefoxDriver();
		}
	}
	
	public static void main(String[] args) {
		//crossBrowser("browser");
		crossBrowser("firefox");
	}
}
