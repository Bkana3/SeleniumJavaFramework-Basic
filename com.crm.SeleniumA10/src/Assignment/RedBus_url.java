package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus_url {

	public static void main(String[] args) throws InterruptedException {
		
		String expected_url = "https://www.redbus.in/";
		
		ChromeDriver cd= new ChromeDriver();
		//TODO Auto-generated method stub
		
		cd.manage().window().maximize();
		
		//for Waiting condition 
		Thread.sleep(20);
		
		cd.get("https://www.redbus.in/");
		
		String actual_url= cd.getCurrentUrl();
		
		if (expected_url.equals(actual_url)) {
			System.out.println("I am in RedBus page.");
		} else {
				System.out.println("I am not in RedBus page.");
		}
		
		Thread.sleep(2000);
		cd.close();
	}
}