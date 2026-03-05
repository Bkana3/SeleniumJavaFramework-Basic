package Basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyURL {
	
	public static void main(String[] args) throws InterruptedException {
		
		String expected_url = "https://demowebshop.tricentis.com/";
		
		ChromeDriver cd= new ChromeDriver();
		//TODO Auto-generated method stub
		
		cd.manage().window().maximize();
		
		//for Waiting condition 
		Thread.sleep(20);
		
		cd.get("https://demowebshop.tricentis.com/");
		
		String actual_url= cd.getCurrentUrl();
		
		if (expected_url.equals(actual_url)) {
			System.out.println("I am in DWS page.");
		} else {
				System.out.println("I am not in DWS page.");
		}
		
		Thread.sleep(2000);
		cd.close();
		
		
	}
}
