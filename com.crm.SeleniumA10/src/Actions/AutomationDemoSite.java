package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import graphql.language.Selection;

public class AutomationDemoSite {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
		WebElement first = driver.findElement(By.xpath("//input[@placeholder=\'First Name\']"));
		act.keyDown(Keys.TAB).sendKeys(first, "Krishna").perform();
		
		act.keyDown(Keys.TAB).sendKeys("Bejgamwar").perform();
		act.keyDown(Keys.TAB).sendKeys("AT. POST. Narsi").perform();
		act.keyDown(Keys.TAB).sendKeys("rishnabejgamwar17gmail.com").perform();
		act.keyDown(Keys.TAB).sendKeys("7789456158").perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name=\'radiooptions\']")).click();
		driver.findElement(By.id("checkbox1")).click();
		driver.findElement(By.id("checkbox2")).click();
		driver.findElement(By.id("checkbox3")).click();
		
		driver.findElement(By.id("msdd")).click();
		driver.findElement(By.xpath("//a[contains(text(),'English')]")).click();
		
		WebElement single = driver.findElement(By.id("Skills"));
	
		Select sel = new Select(single);
		sel.selectByVisibleText("Java");
		
		driver.findElement(By.xpath("//span[@role=\"combobox\"]")).click();
		
		driver.findElement(By.xpath("(//li[@role=\"treeitem\"])[6]")).click();
		
		WebElement year = driver.findElement(By.id("yearbox"));
		year.click();
		Select sel1 = new Select(year);
		sel1.selectByVisibleText("2003");
		
	    WebElement month = driver.findElement(By.xpath("//select[@placeholder=\"Month\"]"));
	    month.click();
	    Select sel2 = new Select(month);
	    sel2.selectByValue("January");
	    
	    WebElement day = driver.findElement(By.id("daybox"));
	    day.click();
	    Select sel3 = new Select(day);
	    sel3.selectByIndex(1);
		
	    driver.findElement(By.id("firstpassword")).sendKeys("kana@2003");
	    
	    driver.findElement(By.id("secondpassword")).sendKeys("kana@2003");
	    //driver.findElement(By.id("submitbtn")).click();
	    driver.findElement(By.id("Button1")).click();
	    
	    
	   // driver.findElement(By.id("imagesrc")).click();
	    
	    
	}
}



































