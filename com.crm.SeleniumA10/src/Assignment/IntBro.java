package Assignment;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class IntBro {
	public static void main(String[] args) {
		
		InternetExplorerDriver Id= new InternetExplorerDriver();
		
		Id.get("https://www.instagram.com/");
		
		Id.manage().window().maximize();
	}
}
