package Assignment;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxBro {
	
	public static void main(String[] args) {
		
		FirefoxDriver Fd = new FirefoxDriver();
		
		Fd.get("https://www.facebook.com/");
		
		Fd.manage().window().fullscreen();
		
		
	}
}
