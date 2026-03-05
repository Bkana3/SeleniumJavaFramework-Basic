package Assignment;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeBro {
	
	public static void main(String[] args) {
		
		EdgeDriver Ed= new EdgeDriver();
		
		Ed.get("https://www.jiocinema.com/");
		
		Ed.manage().window().fullscreen();
	}
}
