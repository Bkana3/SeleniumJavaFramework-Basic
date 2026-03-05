package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		
		WebElement wordPDF = driver.findElement(By.xpath("//input[@type='file']"));
		//WebElement wordPDF = driver.findElement(By.id("html5_1im6nqdl41ns1103blg0aga19484"));				//It will not working 
		
		wordPDF.sendKeys("D:\\SeleniumFiles\\Articles.docx");
	}
}
