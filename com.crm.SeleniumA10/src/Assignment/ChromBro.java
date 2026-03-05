package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class ChromBro {
	public static void main(String[] args) {
		
		ChromeDriver Cd = new ChromeDriver();
		
		Cd.get("https://www.youtube.com/");
		
		Cd.manage().window().fullscreen();
		
		Cd.close();
	}
}
