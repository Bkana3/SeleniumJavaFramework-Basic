package UtilityClass;

public class loginpage extends DwsBase {

	public static void main(String[] args) throws InterruptedException {
		
		perCondition("browser");
		Thread.sleep(2000);
		login();
		Thread.sleep(2000);
		logout();
		postCondition();
	}
}
