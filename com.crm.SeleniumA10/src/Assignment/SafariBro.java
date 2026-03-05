package Assignment;

import org.openqa.selenium.safari.SafariDriver;

public class SafariBro {
	public static void main(String[] args) {
		
		SafariDriver Sb= new SafariDriver();
		
		Sb.get("https://www.hotstar.com/in");
		
		Sb.manage().window().fullscreen();
		
		//Sb.quit();
	}
}
